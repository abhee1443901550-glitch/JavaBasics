package Basics;
import java.util.Scanner;
public class Calculator {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1:");
        float n1 = sc.nextFloat();
        System.out.print("Enter number 2:");
        float n2 = sc.nextFloat();
        System.out.println("Please enter you choice");
        System.out.println("1 for additon\n2 for subtraction\n3 for multiplication\n4 for division");
        int choice = sc.nextInt();
        if(choice==1) System.out.println("Addition is:"+(n1+n2));
        else if(choice==2) System.out.println("Subraction is:"+(n1-n2));
        else if(choice==3) System.out.println("Multiplication is:"+(n1*n2));
        else if(choice==4){
            if(n2!=0) System.out.println("division is:"+(n1/n2));
            else System.out.println("Not defined");
        }
        else System.out.println("Invalid choice!!");
    }
}
