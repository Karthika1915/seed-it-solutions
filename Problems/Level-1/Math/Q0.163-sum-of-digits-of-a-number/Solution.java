/**
 * Problem: Q0.163 - Sum of Digits of a Number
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
        int n=sc.nextInt();
        int sum=0;
        while(n>0){
            int dig=n%10;
            sum=sum+dig;
            n=n/10;
        }
        System.out.print(sum);
    }
}
