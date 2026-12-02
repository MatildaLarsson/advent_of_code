package src;
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("2026/input.txt"));

            Runnable r = new D2();
            r.run(sc);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
