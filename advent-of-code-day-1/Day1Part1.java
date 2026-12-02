import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class Day1Part1 {
    public static void main(String[] args) {
        /* read file */
        List<String> input = new ArrayList<String>();
        try (BufferedReader br = new BufferedReader(new FileReader("./advent-of-code-day-1/input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                input.add(line);
            }
        } catch (IOException e) {
            System.out.println("error reading file");
        }
        /* * * * */

        Map<String, Integer> m = new TreeMap<>();
        for (String item : input) {
            int currentValue = m.get(item) != null ? m.get(item) : 0;
            m.put(item, currentValue + 1);
        }

        ArrayList<String> l = new ArrayList<>(m.keySet());

        int product = 1;
        for (int i = 0; i < 3; i++) {
            String maxKey = "";
            int maxValue = 0;
            for (String item : l) {
                if (m.get(item) > maxValue) {
                    maxKey = item;
                    maxValue = m.get(item);
                }
            }
            product *= Integer.parseInt(maxKey);
            l.remove(maxKey);
        }

        System.out.println(product);
    }
}