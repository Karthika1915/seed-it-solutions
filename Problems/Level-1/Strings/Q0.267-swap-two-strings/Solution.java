/**
 * Problem: Q0.267 - Swap Two Strings
 * Category: Strings
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2027-01-01
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        String s=sc.nextLine();
        String s1=sc.nextLine();
        String temp=s;
        s=s1;
        s1=temp;
        System.out.println(s);
        System.out.println(s1);
    }
}
