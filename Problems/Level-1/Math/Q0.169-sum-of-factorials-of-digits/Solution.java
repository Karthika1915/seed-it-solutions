/**
 * Problem: Q0.169 - Sum of Factorials of Digits
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-29
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        long n=sc.nextLong();
        long sum=0;
        while(n>0){
            int digit=(int)(n%10);
            int fact =1;
            for(int i=1;i<=digit;i++){
                fact=fact*i;
            }
            sum+=fact;
            n/=10;
        }
        System.out.println(sum);
    }
}
