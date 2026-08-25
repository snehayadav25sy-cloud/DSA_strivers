package Basics;

import java.util.Scanner;

public class CountDigitsClass {
    public int CountDigits( int n){
        int count = 0;
        while(n>0){
            int digit = n%10;
            count++;
            n=n/10;
        }
      return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        CountDigitsClass cd = new CountDigitsClass();
        int result = cd.CountDigits(n);
        System.out.println(result);
    }
}
