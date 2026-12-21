/**
 * Problem: Q0.59 - Check Power of Two
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-21
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        int org=n;
        while(n%2==0){
            n=n/2;
        }
        if(n==1){
            System.out.print("YES");

        }else{
            System.out.print("NO");
        }
    }
}
