package com.picpaytest.services;

import com.picpaytest.domain.user.User;
import com.picpaytest.domain.user.UserType;
import com.picpaytest.dtos.UserAddBalanceDTO;
import com.picpaytest.dtos.UserDTO;
import com.picpaytest.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    public void validateTransaction(User sender, BigDecimal amount) throws Exception {
        if (sender.getType() == UserType.MERCHANT) {
            throw new Exception("Usuário do tipo lojista não está autorizado a realizar transação");
        }
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new Exception("Saldo insuficiente");
        }
    }

    public User findUserById(Long id) throws Exception {
        return this.repository.findUserById(id).orElseThrow(() -> new Exception("Usuário não encontrado!"));
    }

    public void save(User user) {
        this.repository.save(user);
    }

    public User create(UserDTO dto) {
        User newUser = new User(dto);
        this.save(newUser);
        return newUser;
    }

    public List<User> findAll() {
        return this.repository.findAll();
    }

    public void addBalance(Long id, UserAddBalanceDTO dto) throws Exception {
        if (dto.balance().compareTo(BigDecimal.ZERO) == 0) throw new Exception("O valor informado é invalido");
        User user = this.findUserById(id);
        user.setBalance(user.getBalance().add(dto.balance()));
        this.save(user);
    }
}
