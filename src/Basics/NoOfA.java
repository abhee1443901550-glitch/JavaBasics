package Basics;
import java.util.Scanner;
import javax.print.DocFlavor;

public class NoOfA
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String : ");
        String s = sc.next();
        int N = 0 ;
        for(int i =  0 ; i < s.length() ; i++)
        {
            if(s.charAt(i) == 'a' || s.charAt(i) == 'A')
            {
                N++;
            }
        }
        System.out.println("No of a in the string is : "+N);
    }
}
