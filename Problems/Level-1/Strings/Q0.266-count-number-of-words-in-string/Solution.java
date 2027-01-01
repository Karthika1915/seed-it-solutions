/**
 * Problem: Q0.266 - Count Number of Words in String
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
        if(s.isEmpty()){
            System.out.println(0);
        }else{
            String[] words=s.split("\\s+");
            System.out.println(words.length);
        }
    }
}
