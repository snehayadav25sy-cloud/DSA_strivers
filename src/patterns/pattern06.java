package patterns;
import java.util.Scanner;

public class pattern06 {
    void print02(int n) {
        for (int i = 1; i <= n; i++) {
            for (char ch = 'A'; ch<='A'+(n-i); ch++) {
                System.out.print(ch+" ");
            }

            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        patterns.pattern06 p = new patterns.pattern06();
        p.print02(n);

        sc.close();
    }
}