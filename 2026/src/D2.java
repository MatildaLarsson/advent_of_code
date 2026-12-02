package src;

import java.util.Arrays;
import java.util.TreeMap;

public class D2 {
    public int distance(String s) {
        int total = 0;
        String waypoints = "roygbv";
        String prev = "r";

        for (char ch : s.toCharArray()) {
            String current = String.valueOf(ch);
            if (prev.equals(current)) {
                total = total + 6;
            } else {
                int steps = waypoints.indexOf(current) - waypoints.indexOf(prev);
                if (steps < 0) {
                    steps = 6 + steps;
                }
                total = total + steps;
            }
            prev = current;

        }
        return total;
    }

    public String convertPath(String s) {
        TreeMap<Character, Integer> map = new TreeMap<>();


        for (char ch : s.toCharArray()) {
            Main.addOccurences(map, ch);
        }

        char[] red = new char[map.get('r')];
        char[] orange = new char[map.get('o')];
        char[] yellow = new char[map.get('y')];
        char[] green = new char[map.get('g')];
        char[] blue = new char[map.get('b')];
        char[] violet = new char[map.get('v')];

        Arrays.fill(red, 'r');
        Arrays.fill(orange, 'o');
        Arrays.fill(yellow, 'y');
        Arrays.fill(green, 'g');
        Arrays.fill(blue, 'b');
        Arrays.fill(violet, 'v');

        String total = new String(red) + new String(violet) + new String(blue) + new String(green) + new String(yellow) + new String(orange);
        
        return total;
    }
}
