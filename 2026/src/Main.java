package src;
import java.io.*;
import java.util.*;

import src.D1.Superlative;

public class Main {
    public static <K> void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("2026/input.txt"));

            // Parse input and count occurences
            TreeMap<Integer, Integer> map = new TreeMap<>();
            while (sc.hasNext()) {
                int key = sc.nextInt();
                addOccurences(map, key);
            }

            sc.close();

            System.out.println(new D1().multiplyID(map, Superlative.LEAST));

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void addOccurences(TreeMap<Integer, Integer> map, int key) {
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
}
