package Basics;
import java.util.Scanner;
public class SecondLargestInArray {
    public static int SL(int[] arr) {
        if(arr.length<2) {
            System.out.println("Array size is not compatible!");
            return -1;
        }
        int max , sm;
        if(arr[0]<arr[1]) {
            max = 1;
            sm = 0;
        }
        else {
            max = 0;
            sm = 1;
        }
        for (int i = 2; i < arr.length; i++) {
            if (arr[max] < arr[i]) {
                sm = max;
                max = i;
            }
            if ((arr[sm] < arr[i] || arr[sm] == arr[max]) && arr[i] != arr[max]) {
                sm = i;
            }
        }
        if(arr[sm] == arr[max]){
            System.out.println("No distinct second largest element is present in the given array!");
            return -1;
        }
        else {
            return sm;
        }
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] a = new int[1];
            System.out.println("Please enter the elements of the array: ");
            for(int i = 0 ; i < a.length ; i++) {
                a[i] = sc.nextInt();
            }
            System.out.print("Second largest element of the array is : "+a[SL(a)]);
        }
    }
