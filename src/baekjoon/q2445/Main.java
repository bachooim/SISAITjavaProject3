package baekjoon.q2445;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int inp = sc.nextInt();

        for(int i=1; i<=inp; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            for(int j=0; j<2*inp-2*i; j++) {
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=1; i<inp; i++) {
            for(int j=0; j<inp-i; j++) {
                System.out.print("*");
            }
            for(int j=0; j<2*i; j++) {
                System.out.print(" ");
            }
            for(int j=0; j<inp-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
