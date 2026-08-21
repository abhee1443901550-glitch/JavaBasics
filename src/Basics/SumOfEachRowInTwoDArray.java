package Basics;

public class SumOfEachRowInTwoDArray {
    public static void main(String[] args) {
    int[][] arr = {{10,20,30},{40,50,60},{70,80,90}};
    int sum , max = 0;
    for(int i = 0; i < arr.length ; i++) {
        sum = 0;
        for(int j = 0; j < arr[i].length ; j++) {
            sum = sum+arr[i][j];
        }
        System.out.println("Sum of "+(i+1) + " row is : "+sum);
    }

    }
}
