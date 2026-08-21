package patterns;

import java.util.Scanner;

public class pattern05 {
    void print02(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(j);
            }
            for (int j = 1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            for (int j=i; j>=1; j--) {
                System.out.print(j);
            }

            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        pattern05 p = new pattern05();
        p.print02(n);

        sc.close();
    }
}
