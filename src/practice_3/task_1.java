package practice_3;

import java.util.Scanner;

public class task_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }

        for (int i = 1; i < n; i += 2){
            System.out.print(a[i] + " ");
        }

        for (int i = 0; i < n; i += 2){
            System.out.print(a[i] + " ");
        }
    }
}
