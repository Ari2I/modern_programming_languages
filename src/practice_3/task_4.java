package practice_3;

import java.util.Scanner;

public class task_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 3;
        int[][] a = {{1,2,3},{4,5,6},{7,8,9}};

//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                a[i][j] = sc.nextInt();
//            }
//        }

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        while (top <= bottom) {
            for (int i = left; i <= right; i++) {
                System.out.print(a[top][i] + " ");
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                System.out.print(a[i][right] + " ");
            }
            right--;

            for (int i = right; i >= left; i--) {
                System.out.print(a[bottom][i] + " ");
            }
            bottom--;

            for (int i = bottom; i >= top; i--) {
                System.out.print(a[i][left] + " ");
            }
            left++;

        }
    }
}

