/**
 * Problem: Q0.35 - Check Divisibility by 3
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-17
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        if(n%3==0){
            System.out.println("The number is divisible by 3");

        }else{
            int digit=n%3;
            System.out.println("The number is not divisible by 3 and gives a remainder "+digit);
        }
    }
}
