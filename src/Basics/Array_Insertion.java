package Basics;

public class Array_Insertion {
    public static int[] Ins(int[] a , int id , int v) {
        int[] arr = new int[a.length + 1];
        for(int i = 0 ; i < id ; i++) {
            arr[i] = a[i] ;
        }
        arr[id] = v;
        for(int i = id ; i<arr.length-1 ; i++) {
            arr[i+1] = a[i] ;
        }
        return arr ;
    }
    public static void main(String[] args) {
        int[]  a = {34,79,12,98,33,100};
        a = Ins(a,2,25);
        for(int v : a) {
            System.out.print(v+" ");
        }
    }
}
