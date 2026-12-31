/**
 * Problem: Q0.263 - String Copy
 * Category: Strings
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-31
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static String stringCopy(String s1,String s2){
        s2=s1;
        return s2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here'
        String s1=sc.nextLine();
        String s2="";
        System.out.println(stringCopy(s1,s2));
    }
}
