package br.com.cmarinho.springapp;

import org.springframework.stereotype.Component;

@Component
public class Calculator {
    public int sum(int a, int b){
        return a+b;
    }
    public int sub(int a, int b){
        return a-b;
    }
    public int multi(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        return a/b;
    }
}
