package com.example;

import java.util.HashMap;
import java.util.Map;

public class ElementCounter {

    public static <T> Map<T, Integer> countElements(T[] array) {
        var counts = new HashMap<T, Integer>();
        if (array == null) {
            return counts;
        }

        for (var element : array) {
            counts.merge(element, 1, Integer::sum);
        }

        return counts;
    }

    public static void main(String[] args) {
        var words = new String[]{"apple", "banana", "apple", "orange", "banana", "apple"};
        var result = countElements(words);
        System.out.println(result);
    }
}
