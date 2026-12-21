/**
 * Problem: Q0.209 - Check Happy Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .cprogramming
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
        long n=sc.nextLong();
        boolean isPronic=false;
        for(long i=0;i*(i+1)<=n;i++){
           if(i*(i+1)==n){
                   isPronic=true;
                   break; 
            }   
        }
        if(isPronic){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }
    }
}
