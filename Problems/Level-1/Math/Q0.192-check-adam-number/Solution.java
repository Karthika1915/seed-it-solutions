/**
 * Problem: Q0.192 - Check Adam Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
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
        int sq=n*n;
        int rev=0;
        while(temp>0){
            int rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }
        int revsq=rev*rev;
        int rev1=0;
        while(revsq>0){
            int rem1=revsq%10;
            rev1=rev1*10+rem1;
            revsq/=10;
        }
        if(rev1==sq){
            System.out.print("Yes");
        }else{
            System.out.print("No");
        }
    }
}
