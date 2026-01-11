package org.example;

public class question9 {
    public static void main(String[] args) {
        String word="abracadabra";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (word.indexOf(word.charAt(i))==word.lastIndexOf(word.charAt(i))){
                System.out.println("First non-repeating character: "+word.charAt(i));
                break;
            }

        }
    }
}
