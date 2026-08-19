package Basics;

public class Best_timeto_buyandsell_stock {
    public static int maxProfit(int[] arr) {
        int min = arr[0];
        int maxprofit = 0;
        int currentvalue ;
        for(int i = 1 ; i < arr.length ; i++) {
            if(arr[i] < min) {
                min = arr[i];
                currentvalue = 0 ;
            }
            else {
                currentvalue = arr[i] - min ;
            }
            if(currentvalue > maxprofit) {
                maxprofit = currentvalue ;
            }
        }
        return maxprofit ;
    }
    public static void main(String[] args) {
        int[] a = {7 , 1 , 5, 3 , 6 , 4};
        System.out.println("Maximum profit from the array : "+maxProfit(a));
    }
}
