package com.mycompany.atm;

public class Account {
    private int accountNo;
    private String name ;
    private float ammount ;

    public void insert (int a, String n ,float amt){
        this.accountNo=a;
        this.name=n;
        this.ammount=amt;
    }
    
    public void deposit(float amt){
        this.ammount=this.ammount+amt ;
        System.out.println(amt +"deposit");
        
    }

    public void withdrow(float amt){
     if (amt >ammount)
            System.out.println("sorry no money in your account ");
        else     this.ammount=this.ammount-amt;
        System.out.println(amt +"withdrowed");
    }
    
    public void check(){
        System.out.println(" Balance ="+ this.ammount);
    }

    @Override
    public String toString() {
        return "Account{" + "accountNo=" + accountNo + ", name=" + name + ", ammount=" + ammount + '}';
    }
    
}
