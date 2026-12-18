/**
 * Problem: Q0.47 - Check Uppercase or Lowercase Letter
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
        char ch=sc.next().charAt(0);
        if(ch>='a' && ch<='z'){
            System.out.print("LOWERCASE");
        }else{
            System.out.print("UPPERCASE");
        }
    }
}
