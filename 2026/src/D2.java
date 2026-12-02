package src;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class D2 implements Runnable {

    public int distance(String s) {
        String waypoints = "roygbv";
        String prev = "r";

        int total = 0;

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
        int length = s.length();
        Character[] chars = new Character[length];
        for (int i = 0; i < length; i++) {
            chars[i] = s.charAt(i);
        }

        Arrays.sort(chars, new Comparator<Character>() {
            @Override
            // Too wonky?
            public int compare(Character a, Character b) {
                if (a==b) {
                    return 0;
                } else if (a == 'r') {
                    return -1;
                } else if (a == 'v' && b != 'r') {
                    return -1;
                } else if (a == 'b' && b != 'r' && b != 'v') {
                    return -1;
                } else if (a == 'g' && b != 'r' && b != 'v' && b != 'b') {
                    return -1;
                } else if (a == 'y' && b != 'r' && b != 'v' && b != 'b' && b != 'g') {
                    return -1;
                } else if (a == 'o' && b != 'r' && b != 'v' && b != 'b' && b != 'g' && b != 'y') {
                    return -1;
                } else return 1;
            }
        });

        StringBuilder sb = new StringBuilder();
        for (Character ch : chars) {
            sb.append(ch);
        }

        return sb.toString();
    }


    public void run(Scanner sc) {
        // Parse input
        String s = sc.nextLine();

        D2 d2 = new D2();
        String newString = d2.convertPath(s);
        int result = d2.distance(newString);
        System.out.println(result);
    }
}
