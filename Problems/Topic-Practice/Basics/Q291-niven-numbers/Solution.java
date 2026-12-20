/**
 * Problem: Q291 - Niven Numbers
 * Category: Basics
 * Difficulty: Beginner
 * Level: Topic Practice
 * Track: LCD
 * Tags: Conditional Statements, cprogram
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
        int a=sc.nextInt();
        int org=a;
        int sum=0;
        while(a>0){
            int rem=a%10;
            sum=sum+rem;
            a/=10;
        }
        if(org%sum==0){
            System.out.print(org/sum);

        }else{
            System.out.print("0");
        }
    }
}
