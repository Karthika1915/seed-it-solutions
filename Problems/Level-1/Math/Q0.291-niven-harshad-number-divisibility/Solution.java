/**
 * Problem: Q0.291 - Niven / Harshad Number Divisibility
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: cprogram
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-19
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        while(temp>0){
            int rem=temp%10;
            sum+=rem;
            temp/=10;
        }
        if(n%sum==0){
            System.out.print(n/sum);

        }else{
            System.out.print("0");
            
        }

    }
}
