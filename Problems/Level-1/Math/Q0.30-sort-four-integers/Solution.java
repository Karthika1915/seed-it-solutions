/**
 * Problem: Q0.30 - Sort Four Integers
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-16
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int a=sc.nextInt();int b=sc.nextInt();int c=sc.nextInt();int d=sc.nextInt();
        int temp;
        if (a>b){
            temp=a;
            a=b;
            b=temp;
        }if(a>c){
            temp=a;
            a=c;
            c=temp;
        }if(a>d){
            temp=a;
            a=d;
            d=temp;
        }if(b>c){
            temp=b;
            b=c;
            c=temp;
        }if(b>d){
            temp=b;
            b=d;
            d=temp;
        }if(c>d){
            temp=c;
            c=d;
            d=temp;
        }
        System.out.println(a+" "+b+" "+c+" "+d);

    }
}
