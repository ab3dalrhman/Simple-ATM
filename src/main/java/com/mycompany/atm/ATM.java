package com.mycompany.atm;

public class ATM {

    public static void main(String[] args) {
        Account a1=new Account ();
    a1.insert(1552, "Ahmad", 550);
    a1.deposit(50);
    a1.withdrow(100);
    a1.check();
    
        System.out.println(a1.toString());
    
    }
}
