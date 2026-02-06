package model.entities;

import model.exceptions.DomainException;

public class Account {
    private int number;
    private String holder;
    private double balance; //saldo
    private double withdrawLimit; //limite de saque

    public Account() {
    }

    public Account(int number, String holder, double balance, double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }

    public double getBalance() {
        return balance;
    }

    public void setWithdrawLimit(double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if(balance < amount) {
            throw new DomainException("insufficient account balance");
        }
        if(amount > withdrawLimit) {
            throw new DomainException("amount exceeds withdraw limit");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "data account: " +
                "\nnumber " + number +
                "\nholder " + holder +
                "\nbalance " + balance;
    }
}
