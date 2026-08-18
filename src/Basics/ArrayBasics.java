package Basics;

public class ArrayBasics {
    public static void update(int[] a) {
        a[0] = 999;
        a = new int[5];
        a[0] = 555;
    }
    public static int[] create() {
        int[] a = {90,85,78,88,95};
        return a;
    }
    public static void main(String[] args) {
        int[] arr1 = create();
        for(int i = 0; i < arr1.length ; i++) {
            System.out.println(arr1[i]);
        }
        int[] arr = new int[7];
        update(arr);
        System.out.println(arr[0]);
        System.out.println("length of the array : "+arr.length);
        System.out.println("First element of the array : "+arr[0]);
        System.out.println("Last element of the array : "+arr[6]);
        arr = new int[]{5, 2, 4, 5, 9};
        for(int i = 0; i<5; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("Table of 7");
        arr = new int[10];
        for(int i = 0;i < arr.length;i++) {
            arr[i] = 7*(i+1);
            System.out.println(arr[i]);
        }
    }

}
