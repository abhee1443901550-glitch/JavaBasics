package Basics;

public class RotaterSquareMatrixClockWiseBy90Degree {
    public static int[][] rotateMatrix(int[][] a) {
//        if (a.length != a[0].length) {
//            System.out.println("Matrix is not Square that's why action is not performable!!");
//            return null;
//        }
        int[][] newarr = new int[a.length][a[0].length];
        for (int i = 0 ; i < a.length; i++) {
            for (int j = a[i].length-1; j >= 0; j--) {
                newarr[i][a.length-1-j] = a[j][i];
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
