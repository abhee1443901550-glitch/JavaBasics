package Basics;

public class Matrix_Transpose_IN_2D_Array {
    public static int[][] transpose(int [][] arr)
    {
        if(arr==null)
        {
            return null;
        }
        else
        {
            int[][] a = new int[arr[0].length][arr.length];
            for(int i = 0 ; i < arr.length ; i++)
            {
                for(int j = 0 ; j < arr[0].length ; j++)
                {
                    a[j][i] = arr[i][j];
                }
            }
            return a ;
        }
    }
    public static void main(String[] args) {
        int[][] arr = {{10, 20, 30}, {40, 50, 60}};
        arr = transpose(arr);
        for (int i = 0; i < arr.length; i++)
        {
            for(int y = 0 ; y < arr[0].length; y++)
            {
                System.out.print(arr[i][y]+" ");
            }
            System.out.println();
        }

    }
}
