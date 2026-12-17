/**
 * Problem: Q0.17 - Octal or Hexadecimal to Decimal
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
        if(sc.hasNext()){
            String input=sc.next();
            int decimal=Integer.decode(input);
            System.out.println(decimal);
        }
    }
}
