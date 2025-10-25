package com.aop;

import com.aop.services.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //System.out.printf("Hello and welcome!");

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        PaymentService paymentObject = context.getBean("payment", PaymentService.class);

        //auth, print:PaymentStarted
        paymentObject.makePayment(20000);


    }
}