package src;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;


public class D1 {
    public int multiplyID(TreeMap<Integer, Integer> map, Superlative s) {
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
}
