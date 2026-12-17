/**
 * Problem: Q0.58 - Print Even Numbers in Given Range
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
        int n =sc.nextInt();
        int n1=sc.nextInt();
        for(int i=n;i<=n1;i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
           
        }
        
        
        
    }
}
