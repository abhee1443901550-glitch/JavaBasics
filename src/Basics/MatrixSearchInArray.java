package Basics;
import java.util.Scanner;
public class MatrixSearchInArray
{
    public static void search(int[][] a, int v)
    {
        if(a == null || a.length < 1)
        {
            System.out.print("Invalid array");
            return ;
        }
        else
        {
            for(int i = 0 ; i < a.length ; i++)
            {
                for(int j = 0 ; j < a[i].length ; j++)
                {
                    if(a[i][j]==v)
                    {
                        System.out.println("Element "+v+" is found at position ["+(i+1)+","+(j+1)+"]");
                       return;
                    }
                }
            }
            System.out.println("Element is not present in the matrix!");
            return ;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[][] arr = {{10,20,30,40},{50,60,70,80}};
        System.out.print("Enter the number you want to search in the matrix : ");
        int value = sc.nextInt();
        search(arr , value);
    }
}
