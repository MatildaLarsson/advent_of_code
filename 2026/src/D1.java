package src;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Scanner;

public class D1 implements Runnable {
    public int multiplyID(HashMap<Integer, Integer> map, Superlative s) {
        int total = 1;

        List<Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        if (s == Superlative.MOST) {
            list.sort(Entry.comparingByValue(Comparator.reverseOrder()));
        } else {
            list.sort(Entry.comparingByValue());
        }
        for (int i = 0; i < 3; i++) {
            int key = list.get(i).getKey();
            total = total * key;
        }
        return total;
    }

    public enum Superlative {
        LEAST,
        MOST
    }


    public void run(Scanner sc) {
        // Parse input and count occurences
        HashMap<Integer, Integer> map = new HashMap<>();
        while (sc.hasNext()) {
            int key = sc.nextInt();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        D1 d1 = new D1();
        int result = d1.multiplyID(map, Superlative.LEAST);
        System.out.println(result);
    }
}
