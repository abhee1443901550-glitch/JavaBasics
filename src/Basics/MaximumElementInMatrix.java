package Basics;
import java.util.Scanner;
public class MaximumElementInMatrix
{
    public static void search(int[][] a)
    {
        if(a == null || a.length < 1)
        {
            System.out.print("Invalid array");
            return ;
        }
        int max = a[0][0];
        int maxc = 0 , maxr = 0;
        for(int i = 0 ; i < a.length ; i++)
        {
            for(int j = 0 ; j < a[i].length ; j++)
            {
                if(a[i][j]>max)
                {
                    max=a[i][j];
                    maxr=i+1;
                    maxc=j+1;
                }
            }
        }
        System.out.println("Maximum element is "+max+" found at position ["+maxr+","+maxc+"]");

    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[][] arr = {{10,20,30,40},{50,60,70,80}};
        search(arr);
    }
}
