package com.attraction.session07_bai03;

import com.attraction.session07_bai03.service.BankingService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session07Bai03Application {

    @Autowired
    private BankingService bankingService;

    public static void main(String[] args) {
        SpringApplication.run(Session07Bai03Application.class, args);
    }

    @PostConstruct
    public void testOTP() {

        System.out.println(
                bankingService.withdraw(5000, "123456")
        );

        System.out.println(
                bankingService.transfer("userB", 1000, "123456")
        );

        System.out.println(
                bankingService.getBalance()
        );

    }
}