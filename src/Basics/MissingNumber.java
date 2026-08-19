package Basics;

public class MissingNumber {
    public static void missingNumber(int[] a) {
        int n = a.length;
        int expectedsum = (n*(n+1))/2;
        int actualsum=0;
        for(int i = 0 ; i < a.length ; i++ ) {
            actualsum=actualsum+a[i];
        }
        System.out.println(expectedsum-actualsum);
    }
    public static void main(String[] args) {
        int[] arr = {0,1,3,6,5,2};
        missingNumber(arr);
    }
}
