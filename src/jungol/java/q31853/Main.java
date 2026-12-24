package jungol.java.q31853;

import java.util.Scanner;
import java.util.StringTokenizer;

// 문하늘 -------------------------------
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String[] answers = str.split(" ");
//        for(String answer : answers){
//            System.out.println(answer);
//        }
        for (int i =0; i<answers.length;i++){
            System.out.printf("%d. %s\n",i+1,answers[i]);
        }
    }
}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String inp = sc.nextLine();
//
//        StringTokenizer st = new StringTokenizer(inp);
//        int n = 1;
//        while (st.hasMoreTokens()) {
//            String token = st.nextToken();
//            System.out.println(n++ + ". " + token);
//        }
//    }
//}
