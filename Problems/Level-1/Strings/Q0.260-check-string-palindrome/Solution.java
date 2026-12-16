/**
 * Problem: Q0.260 - Check String Palindrome
 * Category: Strings
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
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
        String n=sc.nextLine();
        String rev="";
        String original=n;
        int i=n.length() - 1;
        while(i>=0){
           rev=rev+n.charAt(i);
           i--;
        }
        if(n.equals(rev)){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
