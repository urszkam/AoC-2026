package day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Main {

    private static int calcDistance(String path, char prev, char c) {
    if (path.indexOf(prev) < path.indexOf(c))
        return path.indexOf(c) - path.indexOf(prev);
    return path.length() - path.indexOf(prev) + path.indexOf(c);
    }
    public static void main(String[] args) {
        String path = "roygbv";
        int distance = 0;
        char prev = path.charAt(0);
        int buff;
        
        try (BufferedReader br = new BufferedReader(
            new FileReader("input.txt"))) {
            while((buff = br.read()) != -1) {
                char c = (char) buff;
                distance += calcDistance(path, prev, c);
                prev = c;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        System.out.printf("distance: %d%n", distance);
    }
}
