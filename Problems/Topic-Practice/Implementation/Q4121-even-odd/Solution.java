/**
 * Problem: Q4121 - Even odd
 * Category: Implementation
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: CCD
 * Tags: Even, Odd, Modulo, Functions & Scope
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-27
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            int a=sc.nextInt();
            if(a%2==0){
                System.out.println("Even");
            }else{
                System.out.println("Odd");
            }
        }
             
    }
}
