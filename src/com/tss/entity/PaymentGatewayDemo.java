package com.tss.entity;

import java.util.Scanner;

public class PaymentGatewayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Payment Amount:");
        int amount = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter Payment Time:");
        String time = sc.nextLine();

        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. NetBanking");

        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        Payment payment;
        switch (choice) {
            case 1:
                payment = new CreditCardPayment(amount, time);
                break;
            case 2:
                payment = new UPIPayment(amount, time);
                break;
            case 3:
                payment = new NetBankingPayment(amount, time);
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        payment.collectDetails(sc);
        payment.processPayment();
    }

}
