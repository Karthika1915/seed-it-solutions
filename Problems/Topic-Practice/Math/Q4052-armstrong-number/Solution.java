/**
 * Problem: Q4052 - Armstrong Number
 * Category: Math
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: CCD
 * Tags: Armstrong number, Digit manipulation, Power calculation, Mathematics
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-20
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // your code goes here
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            int a=sc.nextInt();
            int org=a;
            int count=0;
            while(a>0){
                count++;
                a/=10;
            }
            int temp=org;
            int sum=0;
            while(temp>0){
                int rem=temp%10;
                int j=1;
                int pow=1;
                while(j<=count){
                    pow=pow*rem;
                    j++;
                }
                sum+=pow;
                temp/=10;
            }
            if(sum==org){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
        
    }
}
