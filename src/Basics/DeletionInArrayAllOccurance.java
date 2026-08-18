package Basics;

public class DeletionInArrayAllOccurance {
    public static int[] deletionArray(int[] a , int value) {
        int count = 0;
       for(int v : a) {
            if(v==value) {
                count++;
            }
        }
        if(count != 0) {
            int ip = 0;
            int[] na = new int[a.length-count];
            for(int i = 0 ; i < a.length ; i++) {
                if(a[i]!=value) {
                    na[ip] = a[i];
                    ip++;
                }
            }
            return na;
        }
        else {
            System.out.println("Element not found!");
            return a;
        }
    }
    public static void main(String[] args) {
        int[] arr = {9,3,4,6,3,2,3};
        arr=deletionArray(arr,3);
        for(int v : arr) {
            System.out.print(v+" ");
        }
    }
}
