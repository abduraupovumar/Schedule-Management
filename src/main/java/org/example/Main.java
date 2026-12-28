package org.example;

import java.util.*;

public class Main {
    static void main() {

        Scanner scan = new Scanner(System.in);

        String text = scan.nextLine();

        String[] words = text.split("\\s+");

        Map<String, Integer> res = new HashMap<>();

        for (String word : words) {
            res.put(word, res.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : res.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue());
        }


        String number = scan.nextLine();

        Set<Integer> set = new HashSet<>();

        int sum = 0;

        for (int i = 0; i < number.length(); i++) {
            if (i % 2 == 0) {
                int numb = Character.getNumericValue(number.charAt(i));
                set.add(numb);
            }
        }

        for (int numb : set) {
            sum += numb;
        }

        System.out.println("Сумма: " + sum);

//github
        //local

    }
}
