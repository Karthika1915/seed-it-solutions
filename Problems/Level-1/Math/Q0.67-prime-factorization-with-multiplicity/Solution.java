/**
 * Problem: Q0.67 - Prime Factorization with Multiplicity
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
        for(int i=2;i<=n;i++){
            int count=0;
            while(n%i==0){
                count++;
                n/=i;
            }
            if(count>0){
                System.out.println(i+"->"+count); 
            } 
        }
    }
}
