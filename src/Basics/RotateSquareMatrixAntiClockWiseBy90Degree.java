package Basics;

public class RotateSquareMatrixAntiClockWiseBy90Degree
{
    public static int[][] rotateMatrix(int[][] a)
    {
        int[][] newarr = new int[a.length][a[0].length];
        for (int j = a.length-1; j >= 0; j--) {
            for (int i = 0 ; i < a.length; i++) {
                newarr[a.length-1-j][i] = a[i][j];
            }

        }
        return newarr;
    }
    public static void main(String[] args)
    {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        arr = rotateMatrix(arr);
        for(int i = 0 ; i < arr.length ; i ++)
        {
            for(int j = 0 ; j < arr[i].length ; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
