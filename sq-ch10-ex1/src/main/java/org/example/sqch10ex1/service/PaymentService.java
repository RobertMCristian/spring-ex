package org.example.sqch10ex1.service;

import org.example.sqch10ex1.exception.NotEnoughMoneyException;
import org.example.sqch10ex1.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public PaymentDetails processPayment(){
        throw new NotEnoughMoneyException();
    }
}
