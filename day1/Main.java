package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        Map<String, Integer> counter = new HashMap<>();
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            while((line = br.readLine()) != null) {
                if (counter.containsKey(line)) {
                    counter.put(line, counter.get(line) + 1);
                } else {
                    counter.put(line, 1);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counter.entrySet());
        entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        List<Map.Entry<String, Integer>> most_three = entries.subList(0,3);
        List<Map.Entry<String, Integer>> least_three = entries.subList(entries.size() -3, entries.size());

        int most = calcProduct(most_three);
        int least = calcProduct(least_three);

        System.out.printf("most: %d, least: %d%n", most, least);
    }

    private static int calcProduct(List<Map.Entry<String, Integer>> entries) {
        int product = 0;
    
        for (Map.Entry<String, Integer> entry : entries) {
            if (product == 0)
                product = Integer.parseInt(entry.getKey());
            else
                product *= Integer.parseInt(entry.getKey());
        }

        return product;
    }
}
