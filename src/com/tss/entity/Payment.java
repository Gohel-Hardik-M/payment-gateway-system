package com.tss.entity;
import java.util.Scanner;


abstract class Payment {
    protected int amount;
    protected String time;

    public Payment(int amount, String time) {
        this.amount = amount;
        this.time = time;
    }

    abstract void collectDetails(Scanner sc);
    abstract void processPayment();
}


class CreditCardPayment extends Payment {
    private String cardNumber;
    private String cvv;

    public CreditCardPayment(int amount, String time) {
        super(amount, time);
    }

    @Override
    void collectDetails(Scanner sc) {
        System.out.println("Enter Card Number:");
        cardNumber = sc.nextLine();
        System.out.println("Enter CVV:");
        cvv = sc.nextLine();
    }

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        System.out.println("Amount: " + amount + " at " + time);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Payment Successful!");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(int amount, String time) {
        super(amount, time);
    }

    @Override
    void collectDetails(Scanner sc) {
        System.out.println("Enter UPI ID:");
        upiId = sc.nextLine();
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment...");
        System.out.println("Amount: " + amount + " at " + time);
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Successful!");
    }
}


class NetBankingPayment extends Payment {
    private String username;
    private String password;

    public NetBankingPayment(int amount, String time) {
        super(amount, time);
    }

    @Override
    void collectDetails(Scanner sc) {
        System.out.println("Enter NetBanking Username:");
        username = sc.nextLine();
        System.out.println("Enter Password:");
        password = sc.nextLine();
    }

    @Override
    void processPayment() {
        System.out.println("Processing NetBanking Payment...");
        System.out.println("Amount: " + amount + " at " + time);
        System.out.println("Username: " + username);
        System.out.println("Payment Successful!");
    }
}




