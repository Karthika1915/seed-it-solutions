/**
 * Problem: Q0.70 - Running Min, Max, Sum and Average Until Sentinel
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-30
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int num=sc.nextInt();
        int min=num;
        int max=num;
        int sum=0;
        int count=0;
        while(num!=-1){
            if(num<min){
                min=num;
            }
            if(num>max){
                max=num;
            }
            sum+=num;
            count++;
            num=sc.nextInt();

        }
        double avg=(double)sum/count;
        System.out.println("Min = "+min);
        System.out.println("Max = "+max);
        System.out.println("Sum = "+sum);
        System.out.printf("Average = %.6f%n",avg);
    }
}
