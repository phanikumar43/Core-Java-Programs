package com.weeklyTests;

public class ReverseString {

    public static void main(String[] args) {

        String str = "My name is Phani Kumar";

        String[] words = str.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {

            String word = words[i];

            int index = words.length - 1 - i;

            if (index % 2 == 0) {
                System.out.print(word.toUpperCase() + " ");
            } else {
                System.out.print(word.toLowerCase() + " ");
            }
        }
    }
}
