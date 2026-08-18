package Basics;

public class DeleteFirstOcurranceValueFromArray {
    public static int[] deleteValue(int[] a , int value) {
        int targetindex=-1;
        for(int i = 0 ;i < a.length ; i++) {
            if(a[i]==value) {
                targetindex=i;
                break;
            }
        }
        if(targetindex!=-1){
            int[] na = new int[a.length-1];
            for(int i = 0 ; i < na.length ; i++) {
                if(i<targetindex) {
                    na[i] = a[i];
                }
                else {
                    na[i] = a[i+1];
                }
            }
            return na;
        }

        else {
            System.out.println("Element is not present in the array!");
            return a;
        }

    }
    public static void main(String[] args) {
        int[] arr = {34,98,98,98,34,86};
        arr = deleteValue(arr,988);
        for(int v : arr) {
            System.out.print(v+" ");
        }
    }
}
