/**
 * Problem: Q0.42 - Student Grade Calculator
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
        int m=sc.nextInt();
        if(m>=91){
            System.out.println("Grade A");
        }else if(76<=m && m<=90){
            System.out.println("Grade B");
        }else if(61<=m && m<=75){
            System.out.println("Grade C");
        }else{
            System.out.println("Grade D");
        }
    }
}
