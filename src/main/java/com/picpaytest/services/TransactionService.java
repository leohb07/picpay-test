package com.picpaytest.services;

import com.picpaytest.domain.transaction.Transaction;
import com.picpaytest.domain.user.User;
import com.picpaytest.dtos.TransactionDTO;
import com.picpaytest.repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class TransactionService {
    @Autowired
    private UserService userService;
    @Autowired
    private TransactionRepository repository;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private NotificationService notificationService;

    public void createTransaction(TransactionDTO transaction) throws Exception {
        User sender = this.userService.findUserById(transaction.senderId());
        User receiver = this.userService.findUserById(transaction.receiverId());
        BigDecimal transactionValue = transaction.value();
        this.validateTransaction(sender, transactionValue);
        Transaction newTransaction = this.saveTransaction(transactionValue, sender, receiver);
        sender.setBalance(sender.getBalance().subtract(transactionValue));
        receiver.setBalance(receiver.getBalance().add(transactionValue));
        this.repository.save(newTransaction);
        this.userService.save(sender);
        this.userService.save(receiver);
        this.sendNotification(sender, receiver);
    }

    private void validateTransaction(User sender, BigDecimal value) throws Exception {
        userService.validateTransaction(sender, value);
        boolean isAuthorized = this.authorizeTransaction();
        if (!isAuthorized) {
            throw new Exception("Transação não autorizada");
        }
    }

    private Transaction saveTransaction(BigDecimal value, User sender, User receiver) {
        Transaction newTransaction = new Transaction();
        newTransaction.setAmount(value);
        newTransaction.setSender(sender);
        newTransaction.setReceiver(receiver);
        newTransaction.setTimestamp(LocalDateTime.now());
        return newTransaction;
    }

    private boolean authorizeTransaction() {
        ResponseEntity<Map> authorizationResponse = this.restTemplate.getForEntity("https://util.devi.tools/api/v2/authorize", Map.class);
        if (authorizationResponse.getStatusCode() == HttpStatus.OK) {
            assert authorizationResponse.getBody() != null;
            String message = (String) authorizationResponse.getBody().get("message");
            return "Autorizado".equalsIgnoreCase(message);
        }
        return false;
    }

    private void sendNotification(User sender, User receiver) {
        this.notificationService.send(sender, "Transação enviada com sucesso!");
        this.notificationService.send(receiver, "Transação recebida com sucesso!");
    }
}

