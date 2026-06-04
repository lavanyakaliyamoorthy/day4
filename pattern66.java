package day4;
import java.util.Scanner;

public class pattern66 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        for(int i = 1; i <= rows; i++) {
            for(int j = 1; j <= cols; j++) {
                System.out.print(j % 2 + " ");
            }
            System.out.println();
        }
    }
}
    
