package org.example;

public class question4 {
    public static void main(String[] args) {

            String word = "madam";
            StringBuilder sb = new StringBuilder(word);
            sb = sb.reverse();
            System.out.println("Reversed word: " + sb);
            System.out.println("Is the word " + word + " a palindrome?" + word.equals(sb.toString()));
        }
    }
