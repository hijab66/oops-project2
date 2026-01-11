package org.example;

public class question6 {
    public static void main(String[] args) {
        String s= "documentation";
        int vowelCount=0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
                vowelCount++;

            }

        }

        System.out.println("Number of vowels in the string: " + vowelCount);



    }
}
