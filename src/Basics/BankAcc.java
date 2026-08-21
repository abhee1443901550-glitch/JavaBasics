package Basics;
import java.util.Scanner;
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
        this.balance = 0;
    }
    public void disInfo() {
        System.out.println("Name : "+this.name);
        System.out.println("Account Numbe : "+this.AccNum);
        System.out.println("Balance : "+this.balance);
    }
    public void deposit(int a) {
        if(a>0) {
            this.balance+=a;
            System.out.println("Updated Balance : "+this.balance);
        }
        else {
            System.out.println("Deposit money must be positive!");
        }
    }
    public void withdraw(int a) {
        if(balance >= a && a > 0) {
            this.balance-=a;
            System.out.println("Updated Balance : "+this.balance);

        }
        else if(balance<a) {
            System.out.println("Insufficient Balance!");
        }
        else if(a<0) {
            System.out.println("Withdraw amount must be greater than zero!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("You don't have a Bank account yet Enter your name to create a account :");
        String name = sc.nextLine();
        BankAcc c1 = new BankAcc(name);
        int rm = 1;
        while(rm==1){
            int choice;
            System.out.println("Enter 1 to See the account details!");
            System.out.println("Enter 2 to Deposit money!");
            System.out.println("Enter 3 to Withdraw money!");
            choice = sc.nextInt();
            if (choice == 1) {
                c1.disInfo();
            }
            else if(choice == 2) {
                System.out.print("Enter Deposit amount : ");
                int wa = sc.nextInt();
                c1.deposit(wa);
            }
            else if(choice == 3) {
                System.out.print("Enter withdraw amount : ");
                int da = sc.nextInt();
                c1.withdraw(da);
            }
            System.out.print("Enter 1 to restart menu and 0 for exit : ");
            rm = sc.nextInt();
        }

    }
}
