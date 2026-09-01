package Basics;

public class MatrixMultiplication
{
    public static int[][] addMatrices(int[][] a, int[][] b)
    {
        if((a == null || b == null) || (a.length < 1 || b.length < 1))
        {
            System.out.println("Invalid array !");
            return null;
        }
        else if(a[0].length != b.length )
        {
            System.out.println("Array Dimensions are not equal !");
            return null;
        }
        int[][] newarr = new int[a.length][b[0].length];
        int sum;
        for(int i = 0 ; i < a.length ; i ++)
        {
            for(int j = 0 ; j < b[0].length ; j++)
            {
                sum = 0;
               for(int k = 0 ; k < a[i].length ; k++)
               {
                   sum+=a[i][k]*b[k][j];
               }
               newarr[i][j] = sum;
            }
        }
        return newarr;
    }
    public static void main(String [] args)
    {
        int[][] a = {{1,2,3},{4,5,6}};
        int[][] b = {{1,2},{3,4},{5,6}};
        int[][] na = addMatrices(a,b);
        for(int i = 0 ; i < na.length ; i ++)
        {
            for(int j = 0 ; j < na[0].length ; j++)
            {
                System.out.print(na[i][j]+" ");
            }
            System.out.println();
        }
    }
}
