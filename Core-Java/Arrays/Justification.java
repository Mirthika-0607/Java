package com.Arrays;

import java.util.ArrayList;

public class Justification {
    public static void main(String[] args) {

        String[] words = {
                "This", "is", "an", "example", "of", "text", "justification."
        };

        int maxWidth = 16;
        ArrayList<String> list = new ArrayList<>();

        int word = 0;

        while (word < words.length) {

            int start = word;
            int letters = 0;

            // Pick as many words as possible
            while (word < words.length &&
                    letters + words[word].length() + (word - start) <= maxWidth) {
                letters += words[word].length();
                word++;
            }

            int end = word - 1;
            int gaps = end - start;

            StringBuilder sb = new StringBuilder();

            // Last line OR only one word
            if (word == words.length || gaps == 0) {

                for (int i = start; i <= end; i++) {
                    sb.append(words[i]);

                    if (i != end) {
                        sb.append(" ");
                    }
                }

                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }

            } else {

                int totalSpaces = maxWidth - letters;

                int evenSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int i = start; i <= end; i++) {

                    sb.append(words[i]);

                    if (i != end) {

                        for (int j = 0; j < evenSpaces; j++) {
                            sb.append(" ");
                        }

                        if (extraSpaces > 0) {
                            sb.append(" ");
                            extraSpaces--;
                        }
                    }
                }
            }

            list.add(sb.toString());
        }

        for (String s : list) {
            System.out.println("|" + s + "|");
        }
    }
}