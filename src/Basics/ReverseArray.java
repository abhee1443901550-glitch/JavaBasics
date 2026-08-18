package Basics;

public class ReverseArray {
    public static void reverse(int[] arr) {
        if(arr.length<2){
            System.out.println("Invalid size of array!");
            return;
        }
        int a = arr.length-1;
        for(int i = 0 ; i < arr.length/2 ; i++) {
            int temp = arr[i];
            arr[i] = arr[a];
            arr[a] = temp;
            a--;
        }
        for(int value : arr) {
            System.out.print(value + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {32};
        reverse(arr);
    }
}
