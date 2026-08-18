package Basics;

public class Bank_Acc {
    final int AccountNumber;
    String Name;
    int Balance;
    String Type;
    boolean Status;
    int temp = 100;
    final static String BankName = "Kyoutou Bank";
    Bank_Acc (String n , String t , boolean s) {
        temp ++;
        this.AccountNumber = temp;
        this.Name = n;
        this.Type = t;
        this.Status = s;
        System.out.println("Bank account created!");
    }
    public void deposit(int d) {
        if(d>0) {
            this.Balance+=d;
            System.out.println("Balance updated");
            System.out.println("Current Balance : "+Balance);
        }
        else {
            throw new ArithmeticException("Deposit amount can't be negative !");

        }
    }
    public void withdraw(int w) {
        if(Balance >= w && w > 0 && Status == true) {
            this.Balance-=w;
            System.out.println("Balance updated !");
            System.out.println("Current Balance : "+Balance);
        }
        else if(w < 0){
            throw new ArithmeticException("Withdraw amount must be in positive !");
        }
        else if(Status != true) {
            throw new ArithmeticException("Account is not active !");
        }
        else {
            throw new ArithmeticException("Insufficient balance ! ");
        }
    }

    public void DisplayInfo() {
        System.out.println("Bank name : "+BankName);
        System.out.println("Account holder name : "+this.Name);
        System.out.println("Account number : "+this.AccountNumber);
        System.out.println("Account type : "+this.Type);
        if(Status == true) {
            System.out.println("Account status : Active");
            System.out.println("Account balance : "+this.Balance);
        }
        else {
            System.out.println("Account status : Closed !");
        }

    }
}

class Test2 {
    public static void main(String[] args) {

    }
}

