package patterns;

import java.util.Scanner;

public class pattern01 {
    void print01(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        pattern01 p = new pattern01();
        p.print01(n);

        sc.close();
    }
}
