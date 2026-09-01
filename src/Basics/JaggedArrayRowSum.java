package Basics;

public class JaggedArrayRowSum
{
    public static void sumOfEachRow(int[][] arr)
    {
        if(arr == null)
        {
            return ;
        }
        System.out.println("The sum of each row elements is : ");
        for(int i = 0 ; i < arr.length ; i++)
        {
            int sum = 0 ;
            for(int j = 0 ; j < arr[i].length ; j++)
            {
                sum += arr[i][j];
            }
            System.out.println(sum);
        }
    }
    public static void main(String[] args)
    {
        int[][] arr = {
                {10, 20},
                {30, 40, 50, 60},
                {70, 80, 90}
        };
        sumOfEachRow(arr);
    }
}
