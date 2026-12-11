package org.example;

public class Util {

    /**
     * converts each word in a string to title case, words are separated by spaces
     * @param str the input string
     * @return the string with the first letter of each word in uppercase and the rest in lowercase
     */
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.length() > 0) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }

            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}
