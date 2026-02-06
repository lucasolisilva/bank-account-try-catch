package application;

import model.entities.Account;
import model.exceptions.DomainException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("enter account data: ");
            System.out.print("number: ");
            int number = sc.nextInt();
            sc.nextLine();

            System.out.print("holder: ");
            String holder = sc.nextLine();

            System.out.print("initial balance: ");
            double balance = sc.nextDouble();

            System.out.print("withdraw limit: ");
            double withdrawLimit = sc.nextDouble();

            Account account = new Account(number, holder, balance, withdrawLimit);

            System.out.println("\nwould you like to make a deposit or withdraw? ");
            String option = sc.next();
            if ("withdraw".equalsIgnoreCase(option)) {
                System.out.print("\nenter amount for withdraw: ");
                double amount = sc.nextDouble();
                account.withdraw(amount);
            }
            if("deposit".equalsIgnoreCase(option)) {
                System.out.print("enter amount for deposit: ");
                double amount = sc.nextDouble();
                account.deposit(amount);
            }
            else System.out.println("invalid answer");

            System.out.println("\n" + account);

        }
        catch(InputMismatchException e) {
            System.out.println("unexpected format");
        }
        catch(DomainException e) {
        System.out.println("error in operation: " + e.getMessage());
        }
        sc.close();
    }
}