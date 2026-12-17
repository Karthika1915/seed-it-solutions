/**
 * Problem: Q0.36 - Divisibility by 3 and 5 (Hi-Hello)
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
        if(n%3==0 && n%5==0){
            System.out.println("HiHello");
        }else if(n%5==0){
            System.out.println("Hello");
        }else if(n%3==0){
            System.out.println("Hi");
        }

    }
}
