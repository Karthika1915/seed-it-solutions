/**
 * Problem: Q0.181 - Check Palindrome Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-16
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        int rev=0;
        int original=n;
        while(n>0){
            int digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        if(original==rev){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
