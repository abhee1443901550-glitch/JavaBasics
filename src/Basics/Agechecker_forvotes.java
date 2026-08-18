package Basics;
import java.util.Scanner;
public class Agechecker_forvotes {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = sc.nextLine();
        System.out.print("Please enter your age:");
        int age = sc.nextInt();
        if(age>18){
            System.out.println(name+" You are not allowed to give votes in the election:");
        }
        else {
            System.out.println(name+" You are allowed to give votes in the election");
        }
    }
}
