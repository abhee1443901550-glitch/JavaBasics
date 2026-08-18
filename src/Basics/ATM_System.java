package Basics;

public class ATM_System {
    public static void main(String[] args)
    {
        int balance = 5000;
        int withdrawal = 3000;
        if(balance>=withdrawal){
            System.out.println(withdrawal+" Withdrawal successful");
            balance = balance-withdrawal;
            System.out.println("Remaining balance: "+balance);
        }
        else {
            System.out.println("Insufficient balance!!");
        }

    }
}
