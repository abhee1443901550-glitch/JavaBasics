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
        else if(a.length != b[0].length || a[0].length != b.length)
        {
            System.out.println("Array lengths are not equal !");
            return null;
        }
        int[][] newarr = new int[a.length][a[0].length];
        for(int i = 0 ; i < a.length-1 ; i ++)
        {
            for(int j = 0 ; j < a[0].length-1 ; j++)
            {
                newarr[i][j] = a[i][j] * b[j][i] + a[i][j+1] * b[j+1][j];
            }
        }
        return newarr;
    }
    public static void main(String [] args)
    {
        int[][] a = {{1,2,3,},{1,2,3},{1,2,3}};
        int[][] b = {{1,2,3,},{1,2,3},{1,2,3}};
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
