/**
 * Problem: Q0.33 - Check if Two Numbers are Equal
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
        int n1=sc.nextInt();
        if(n==n1){
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal");
        }
    }
}
