package patterns;
import java.util.Scanner;

public class pattern07 {
    void print02(int n) {
        for (int i = 0; i < n; i++) {

            for ( char ch =(char)('E'-i); ch <='E'; ch++) {
                System.out.print(ch +" ");
            }

            System.out.println(); // move to next line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of pattern: ");
        int n = sc.nextInt();

        patterns.pattern07 p = new patterns.pattern07();
        p.print02(n);

        sc.close();
    }
}