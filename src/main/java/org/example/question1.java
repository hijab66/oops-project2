package org.example;

public class question1 {
    public static void main(String[] args) {
        String str1="Hello";
        String str2="Java";
        str1=str1+str2;
        str2=str1.substring(0,5);
        System.out.println("str2:"+str2);
        str1=str1.substring(5);
        System.out.println("str1: "+str1);

    }
}
