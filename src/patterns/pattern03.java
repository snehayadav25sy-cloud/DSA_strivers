package patterns;

import java.util.Scanner;

public class pattern03 {
    void print03(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i ; j++) {
                System.out.print(j+1);
            }
            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        pattern03 p = new pattern03();
        p.print03(n);

        sc.close();
    }
}
