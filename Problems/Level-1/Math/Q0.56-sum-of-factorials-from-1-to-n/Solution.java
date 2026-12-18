/**
 * Problem: Q0.56 - Sum of Factorials from 1 to N
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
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
        long fact=1;
        long sum=0;
        for(int i=1;i<=a;i++){
            fact=fact*i;
            sum+=fact;
        }
        System.out.print(sum);
    }
}
