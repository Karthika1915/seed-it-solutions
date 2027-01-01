/**
 * Problem: Q0.271 - Print Duplicate Characters in String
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
        s=s.toLowerCase();
        String result=" ";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch==' '){
                continue;
            }
            int count=0;
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                   count++;    
                }
            }
            if(count>1 && result.indexOf(ch)==-1){
                result+=ch+" ";
            }

        }
        System.out.println(result.toLowerCase());
    }
}
