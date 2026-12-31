/**
 * Problem: Q0.257 - Check if Two Strings are Identical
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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        String s1=new String(sc.next());
        String s2=new String(sc.next());
        if(s1.equals(s2)){
            System.out.print("Same");
        }else{
            System.out.print("Not the same");
        }
    }
}
