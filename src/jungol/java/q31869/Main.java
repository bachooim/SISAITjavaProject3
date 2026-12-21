package jungol.java.q31869;

public class Main {
    public static void main(String[] args) {
        int[][] arr = new int[5][5];

        for (int i = 0; i < 1; i++) {
            for(int j=0; j<arr.length; j++) {
                arr[i][j]=1;
                arr[j][0]=1;
            }
        }

        for(int i=1; i< arr.length; i++) {
            for(int j=1; j<arr[i].length; j++) {
                arr[i][j] = arr[i-1][j] + arr[i][j-1];
            }
        }

        for(int i=0; i<arr.length; i++) {
            for(int j=0; j< arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
