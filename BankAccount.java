
package com.demo;

public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new RuntimeException("Insufficient balance");
        }

        balance -= amount;
        System.out.println("Withdrawal successful");
    }

    public double getBalance() {
        return balance;
    }
}
