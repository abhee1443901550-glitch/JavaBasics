package Basics;

public class Array_Deletion {
    public static int[] del(int[] a , int id) {
        int[] na = new int[a.length-1];
        for(int i = 0 ; i < id ; i++) {
            na[i] = a[i] ;
        }
        for(int i = id ; i < na.length ; i++) {
            na[i] = a[i+1];
        }
        return na ;
    }
    public static void main(String[] args) {
        int[] a = {34,12,98,32,32,22};
        a = del(a,0);
        for(int value : a) {
            System.out.print(value+" ");
        }
    }
}
