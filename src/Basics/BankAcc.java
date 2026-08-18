package Basics;

public class BankAcc {
    String name;
    double balance;
    int AccNum;
    static int count = 100;
    static String BankName = "OpenAI Bank";
    BankAcc(String n){
        this.name = n;
        count++;
        this.AccNum = count;
    }
    public void deposit(int a) {
        if(a>0) {
            this.balance+=a;
            System.out.println("Balance updated");
        }
    }
    public void withdraw(int a) {
        if(balance >= a && a > 0) {
            this.balance-=a;
            System.out.println("Balance updated");
        }
        else if(balance<a) {
            System.out.println("Insufficient Balance!");
        }
        else if(a<0) {
            System.out.println("Withdraw amount must be greater than zero!");
        }
    }
    public static void main(String[] args) {
        BankAcc c1 = new BankAcc("Abhishek");
        System.out.println("Customer name: "+c1.name);
        System.out.println("Bank name: "+BankName);
        System.out.println("Account number: "+c1.AccNum);
        System.out.println("Current Balance: "+c1.balance
        );
        BankAcc c2 = new BankAcc("Omkar");
        System.out.println("Customer name: "+c2.name);
        System.out.println("Bank name: "+BankName);
        System.out.println("Account number: "+c2.AccNum);
        System.out.println("Current Balance: "+c2.balance
        );
        BankAcc c3 = new BankAcc("Vikash");
        c3.deposit(2000);
        System.out.println("Customer name: "+c3.name);
        System.out.println("Bank name: "+BankName);
        System.out.println("Account number: "+c3.AccNum);
        System.out.println("Current Balance: "+c3.balance
        );
        System.out.println("Total Bank Accounts: "+count
        );


    }
}
