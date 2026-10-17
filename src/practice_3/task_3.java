package practice_3;

import java.util.Scanner;
import java.util.Arrays;

public class task_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int j = 0;

        for(int i = 1; i < n; i +=2){
            b[j] = a[i];
            j++;
        }
        for(int i = 0; i < n; i +=2){
            b[j] = a[i];
            j++;
        }
        System.out.print(Arrays.toString(b));
    }
}
