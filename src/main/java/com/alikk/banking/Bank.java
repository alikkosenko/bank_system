package main.java.com.alikk.banking;

import main.java.com.alikk.banking.accounts.Account;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    // Class private properties
    private String name;
    private List<Client> clients;
    private List<Account> accounts;

    // Class constructor
    public Bank(String name) {
        this.name = name;
        this.accounts = new ArrayList<Account>();
        this.clients = new ArrayList<Client>();
    }

    




    public static void main(String[] args) {
        System.out.println("Welcome to main.java.com.alikk.banking.Bank");
    }


}