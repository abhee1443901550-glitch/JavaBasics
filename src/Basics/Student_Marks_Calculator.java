package Basics;
import java.util.Scanner;
public class Student_Marks_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name:");  
        String name = sc.nextLine();
        System.out.println("Enter the marks of your subjects out of 100 marks:");
        System.out.print("Enter the marks of Maths:");
        float M = sc.nextFloat();
        System.out.print("Enter the marks of Science:");
        float S = sc.nextFloat();
        System.out.print("Enter the marks of English:");
        float E = sc.nextFloat();
        float total,percentage;
        boolean Pass;
        total = M+S+E;
        percentage = (M+S+E)/3;
        System.out.println("Name:"+name);
        System.out.println("Total marks obtain out of 300 is:"+total);
        System.out.println("Total percentage is:"+percentage);
        if(percentage>40) Pass = true;
        else Pass=false;
        System.out.println("Pass:"+Pass);


    }
}
