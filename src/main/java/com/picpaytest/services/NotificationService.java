package com.picpaytest.services;

import com.picpaytest.domain.user.User;
import com.picpaytest.dtos.NotificationDTO;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    public void send(User user, String message) {
        String email = user.getEmail();
//        NotificationDTO notificationRequest = new NotificationDTO(email, message);
        System.out.println("Menssagem " + message + " enviada para o email: " + email);
    }
}
