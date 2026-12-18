/**
 * Problem: Q0.230 - Count Odd and Even Elements in Array
 * Category: Arrays
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-18
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int a=sc.nextInt();
        int oddco=0;int evenco=0;
        for(int i=1;i<=a;i++){
            int num=sc.nextInt();
            if(num%2==0){
                evenco++;
            }else{
                oddco++;
            }

        }
        System.out.print(oddco+" "+evenco);
    }
}
