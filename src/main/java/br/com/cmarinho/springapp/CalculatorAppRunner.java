package br.com.cmarinho.springapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CalculatorAppRunner implements CommandLineRunner {

    @Autowired
    private Calculator calculator;
    @Autowired
    private User user;
    @Value("${message}")
    private String message;

    @Override
    public void run(String... args) throws Exception {
        if (!user.isLogged()) return;
        System.out.printf("%n%s, %s!%n", message, user.getNickname());
        System.out.println("1+4=" + calculator.sum(1, 4));
        System.out.println("2x5=" + calculator.multi(2, 5));    }
}