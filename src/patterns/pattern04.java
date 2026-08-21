package patterns;

import java.util.Scanner;

public class pattern04 {
    void print04(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(i);
            }
            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        pattern04 p = new pattern04();
        p.print04(n);

        sc.close();
    }
}
