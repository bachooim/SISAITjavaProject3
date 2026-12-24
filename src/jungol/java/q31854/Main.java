package jungol.java.q31854;

import java.util.Scanner;

// 이승재 -------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String str = sc.next();
//        StringBuilder sb = new StringBuilder();
//        sb.append(str);
//        while (sb.length() > 1) {
//            int n = sc.nextInt();
//            if (sb.length() < n) {
//                sb.delete(sb.length() - 1, sb.length());
//            } else {
//                sb.delete(n - 1, n);
//            }
//            System.out.println(sb.toString());
//        }
//    }
//}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inp = sc.next();
        int len = inp.length() - 1;

        for (int t = 0; t < len; t++) {
            int l = sc.nextInt();

            if (inp.length() > l) {
                inp = inp.substring(0, l - 1) + inp.substring(l);
            } else {
                inp = inp.substring(0, inp.length() - 1);
            }

            System.out.println(inp);
        }
    }
}
