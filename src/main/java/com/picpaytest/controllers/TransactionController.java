package com.picpaytest.controllers;

import com.picpaytest.domain.transaction.Transaction;
import com.picpaytest.dtos.TransactionDTO;
import com.picpaytest.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Transaction> create(@RequestBody TransactionDTO dto) throws Exception {
        Transaction newTransaction = this.transactionService.create(dto);
        return new ResponseEntity<>(newTransaction, HttpStatus.CREATED);
    }
}
