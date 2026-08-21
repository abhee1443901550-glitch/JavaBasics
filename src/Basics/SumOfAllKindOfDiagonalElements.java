package Basics;

public class SumOfAllKindOfDiagonalElements {
    public static void main(String[] args) {
        int[][] arr = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};

        int md = 0, sd = 0, bd = 0;
        for (int i = 0; i < arr.length; i++) {
            md += arr[i][i];
            sd += arr[i][arr.length - 1 - i];
            if(i == arr.length/2) {
                bd = bd + 2 * arr[i][i];
            }
            else {
                bd += arr[i][i] + arr[i][arr.length - 1 - i];
            }

        }
        System.out.println("The sum of main daigonal elements is : "+md);
        System.out.println("The sum of main secondary elements is : "+sd);
        System.out.println("The sum of both daigonal elements is : "+bd);
    }
}