/**
 * Problem: Q0.48 - Simple Arithmetic Expression Evaluator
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
        int a=sc.nextInt();
        char b=sc.next().charAt(0);
        int c=sc.nextInt();
        int result=0;
        switch (b){
            case '+':
               result=a+c;
               break;
            case '-':
               result=a-c;
               break;
            case '*':
               result=a*c;
               break;
            case '/':
               result=a/c;
               break;
        }
        System.out.println(result);
    }
}
