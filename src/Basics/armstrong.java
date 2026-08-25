package Basics;

import java.util.Scanner;

public class armstrong {
    public boolean armStrong(int n) {
        int dup = n;
        int sum = 0;

        while (n > 0) {
            int ld = n % 10;
            sum = sum + (ld * ld * ld);
            n = n / 10;
        }

        if (dup == sum) {
            return true;
        } else {
            return false;

        }
    }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            armstrong cd = new armstrong();
            boolean result = cd.armStrong(n);
            System.out.println(result);
        }
}
