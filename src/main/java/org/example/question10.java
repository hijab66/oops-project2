package org.example;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class question10 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("banana");
        list.add("banana");
        list.add("apple");
        list.add("apple");
        list.add("cherry");
        System.out.println("Original list:"+list);

        ArrayList<String>uniqueList = new ArrayList<>(new LinkedHashSet<>(list));

        System.out.println("List after removing duplicates:"+uniqueList);

    }
}

