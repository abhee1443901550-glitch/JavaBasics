package Basics;
import java.util.Scanner;
public class SecondLargestInArray {
    public static int SL(int[] arr) {
            int max = 0;
            int sm = -1;
            int temp = 1;
            for(int i = 1 ; i < arr.length ; i++) {
                if(arr[max]<arr[i]) {
                    sm = max;
                    max = i;
                    for(int y = i+1 ; y < arr.length ; y++) {
                        if(arr[sm] < arr[y] && arr[y] < arr[max]) {
                            sm = y;
                        }
                    }

                }
            }
            if(max == 0) {
                for(int i = 2 ; i<arr.length ; i++) {
                    if(arr[temp]<arr[i] && arr[i] < arr[max]) {
                        temp = i;
                    }
                }
                sm = temp;
            }
            return sm;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] a = new int[5];
            System.out.println("Please enter the elements of the array: ");
            for(int i = 0 ; i < a.length ; i++) {
                a[i] = sc.nextInt();
            }
            System.out.print("Second largest element of the array is : "+a[SL(a)]);
        }
    }
