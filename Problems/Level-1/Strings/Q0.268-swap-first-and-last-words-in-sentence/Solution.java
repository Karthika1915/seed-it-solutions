/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
 * Category: Strings
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2027-01-01
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        String s=sc.nextLine();
        s=s.trim();
        String[] words=s.split("\\s+");
        String temp=words[0];
        words[0]=words[words.length-1];
        words[words.length-1]=temp;
        System.out.println(String.join(" ",words));
    }
}
