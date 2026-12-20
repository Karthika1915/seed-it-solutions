/**
 * Problem: Q0.63 - Integer Multiplication Without Multiplication Operator
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-20
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();int n1=sc.nextInt();
        int pro=0;
        for (int i=0;i<n1;i++){
            pro=pro+n;
        }
        System.out.print(pro);
    }
}
