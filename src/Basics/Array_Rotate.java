package Basics;
import java.util.Scanner;
public class Array_Rotate {
        public static int[] rotate(int[] nums, int k) {
            if(nums.length < 2 ) {
                System.out.println("Array length is too short to perform the action ! ");
                return nums;
            }
            else if(k==nums.length) {
                System.out.println("Array will remain same! ");
                return nums;
            }
            else if(k > nums.length) {
                k = k%nums.length;
            }
            for(int i = 0 ; i < nums.length/2 ; i++) {
                int temp = nums[i];
                nums[i] = nums[nums.length - 1 - i];
                nums[nums.length - 1 - i] = nums[i];
            }
            for(int i = 0 ; i < k/2 ; i++) {
                int temp = nums[i];
                nums[i] = nums[k-1-i];
                nums[k-1-i] = nums[i];
            }
            for(int i = 0 ; i < (nums.length + k)/2 ; i++) {
                int temp = nums[i];
                nums[i] = nums[nums.length+k-1-i];
                nums[nums.length+k-1-i] = nums[i];
            }
            return nums;
        }
        public static void main (String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the size of array : ");
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array :");
            for(int i = 0 ; i < arr.length ; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Enter number of times want to rotate the array : ");
            int r = sc.nextInt();
            arr = rotate(arr , r);
            for(int i = 0 ; i < arr.length ; i++) {
                System.out.print(arr[i]+" ");
            }
        }
    }
