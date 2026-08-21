package patterns;

import java.util.Scanner;

public class pattern02 {
    void print02(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print("*");
            }
            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        pattern02 p = new pattern02();
        p.print02(n);

        sc.close();
    }
}
