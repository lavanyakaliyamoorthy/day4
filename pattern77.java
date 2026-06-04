package day4;
 import java.util.Scanner;
public class pattern77 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        for(int i = 1; i <= rows; i++) {
            for(int j = 0; j < cols; j++) {
                System.out.print((char)('A' + j) + " ");
            }
            System.out.println();
        }
    }
}

