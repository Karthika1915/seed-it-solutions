/**
 * Problem: Q0.164 - Product of Digits of a Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-18
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int a=sc.nextInt();
        int pro=1;
        while(a>0){
            int digit=a%10;
            pro=pro*digit;
            a=a/10;

        }
        System.out.print(pro);
    }
}
