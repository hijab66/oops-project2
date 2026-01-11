package org.example;

public class question8 {
    public static void main(String[] args) {
        String[] names = {"Anthony", "Anna", "Duck", "Donald", "Omar"};

        System.out.println("Names starting with 'A':");

        for (String name : names) {
            if (name.startsWith("A")) {

                System.out.println(name.toLowerCase());
            }
        }
    }
}