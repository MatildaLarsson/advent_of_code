package src;
import java.io.*;
import java.util.*;

import src.D1.Superlative;

public class Main {
    public static <K> void main(String[] args) {
        //try {
            /*Scanner sc = new Scanner(new File("2026/input.txt"));

            // Parse input and count occurences
            TreeMap<Integer, Integer> map = new TreeMap<>();
            while (sc.hasNext()) {
                int key = sc.nextInt();
                addOccurences(map, key);
            }

            sc.close();*/

            D2 d2 = new D2();
            String newString = d2.convertPath("brgvvbbrbvgbgbrggoogrrrgvborrbrrrogrvbgobrrrgrbgrbvgrvrrgbbbrgrvgbrgbbgoogbrgggrvrrrrrrvrbbogbbbvroovgrggvobrgbrorbogorbbbovoorogrrbgvrgrrroobrvrorrgggvbovbrbgrgbroovrogogrbgbvgoggvobgrvbvgoogroorgbrrvvrbgrgvovbgggvooorgrrvbbrbgbgbbrogogbovrrbborvrgogrogovrrbvrgrbggrrggggrbgbrvogbggrvgvrrbobrovgvbrvgbrobrrrrrbgrrbvrogrboogrorrbvbgrggrrbrrbborrrbgvgrbrgogvorrgbbgbgobvgrgbbggrrbrrbggrvgggvrovrroggrorrrvgrvovvvrrbbbrbrvbbvrrorgborbbgrggrbvvgvbbbgrbgoovvbgbvgogovrvrgggbggrorgggrrbboboobogrbbrrvgrbgbbvrbrogogbgrbbgvgorogbvgrgobvrvgooovrgovgrvgrgvbbbvggggrrrggoobvvvvrorvbgogrrbgbbrgvgrvbvggogbogvrrgrvobborvbrorborbrvgrrrroggggvggvgggbgbvbbrooggvgbbovrovrbrrroogobvobrvrggvgogororbggoobggbbooboovrvogorvvbggrbgrbrbgoggbbvrogoorogrgbbggorgbggggogbovrrgrbrobrgroobbggbgbrrgrrrbgbrgbbrvggrbvgroogrrrrrbbrgvgvgorovvvobbgoobovvrvgobroggbgbgbbbvrggbgorogogvrgggoboogvvvrrbbogorgrgrrorrrgrrrrvrgbrbbgrrgvggvogogbvororrrobggrrogovbbrobogbbovrrgrgvgrrrorvgbrbbgbgrvorrrbvoovrggbvbgrgvrorvobvgrrgvgrrovbrbgvbbobgrggogbborrrrbrrbbgogovrrrogoggrovrrgrrvgvggvgrobbobvoovrggo");
            System.out.println(d2.distance(newString));

        /*} catch (FileNotFoundException e) {
            e.printStackTrace();
        }*/
    }

    public static <K> void addOccurences(TreeMap<K, Integer> map, K key) {
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
}
