package Basics;

public class Move_Zeroes {
    public static void moveZeroes(int[] a) {
        int TrackIndex=0;
        for(int i = 0 ; i < a.length ; i++) {
            if(a[i]!=0) {
                a[TrackIndex] = a[i];
                if(TrackIndex!=i){
                    a[i]=0;
                }
                TrackIndex++;
            }
        }
        for(int value : a) {
            System.out.print(value+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,0,0,0,0,32,10,32,98,0};
        moveZeroes(arr);
    }
}
