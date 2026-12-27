/**
 * Problem: Q163 - Sum of Digits
 * Category: Math
 * Difficulty: Beginner
 * Level: Topic Practice
 * Track: LCD
 * Tags: Number Based Problems
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-27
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
            int rem=n%10;
            sum+=rem;
            n/=10;
        }
        System.out.print(sum);
    }
}
