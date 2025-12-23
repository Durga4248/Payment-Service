package org.example.service;

import org.example.exceptions.CustomException;
import org.example.model.Payment;
import org.example.model.User;
import org.example.repository.PaymentRepository;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PaymentRepository paymentRepository;

    @Transactional( noRollbackFor = CustomException.class, rollbackFor = Exception.class)
    public void test_transaction() throws Exception {
        Payment payment=new Payment();

        payment.setAmount(255.00);
        payment.setOrderId(2l);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaymentMethod("UPI");
        payment.setStatus("SUCCESS");

        User user = new User();
        user.setUsername("Bhavani");
        user.setEnvironment("dev");

        userRepository.save(user);

        if(user.getUsername().contains("vani")){
            throw new CustomException("Exception thrown");
        }
        paymentRepository.save(payment);
    }

}
