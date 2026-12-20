/**
 * Problem: Q0.290 - Armstrong Number Check
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: cprogram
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
        int n=sc.nextInt();
        int count=0;
        int org=n;
        while(n>0){
            count++;
            n/=10;
        }
        int temp=org;
        int sum=0;
        while(temp>0){
            int rem=temp%10;
            int i=1;
            int pow=1;
            while(i<=count){
                pow=pow*rem;
                i++;
            }
            sum=sum+pow;
            temp=temp/10;
        }
        if(org==sum){
            System.out.print("Yes");
        }else{
            System.out.print("No");
        }
    }
}
