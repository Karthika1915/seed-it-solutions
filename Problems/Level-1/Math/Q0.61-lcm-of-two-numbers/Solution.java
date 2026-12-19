/**
 * Problem: Q0.61 - LCM of Two Numbers
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-19
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        long a=sc.nextInt();long b=sc.nextInt();
        long x=a;
        long y=b;
        while(y!=0){
            long rem=x%y;
            x=y;
            y=rem;
        }
        long lcm=(a/x)*b;
        System.out.println(lcm);

    }
}
