package baekjoon.q2442;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String star = "*";
        for (int row = 0; row < n; row++) {
            for (int column = n - 1; column > row; column--) {
                System.out.print(" ");
            }
            System.out.print(star);
            star = star + "*" + "*";
            System.out.println();
        }
    }
}
