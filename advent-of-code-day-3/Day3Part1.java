import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class Day3Part1 {
    public static void main(String[] args) {
        /* read file */
        List<String> input = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("./advent-of-code-day-3/input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                input.add(line);
            }
        } catch (IOException e) {
            System.out.println("error reading file");
        }
        /* * * * */

        // a tree is part of a square if there are three other trees that are vertically, horizontally, and vertically spaced the same amount from the initial tree
        // after finding a square, add an array of those trees' coordinates to an array to keep track of what squares have already been found
        // only need to check one corner of any square

        // list of squares, each square represented as a list of 4 trees, each tree represented as a list of coordinates
        // example: {([0,1], [2,3], [4,5], [1,0]), ([0,1], [2,3], [4,5], [1,0]), ([0,1], [2,3], [4,5], [1,0])}
        List<List<List<Integer>>> foundSquares = new ArrayList<>();

        for (int i = 0; i < input.size() - 1; i++) {
            //String line = input.get(i);
            for (int j = 0; j < input.get(i).length() - 1; j++) {
                //System.out.println(i + "," + j);
                for (int k = 1; k < input.get(i).length() - j; k++) {
                    //System.out.println(k);
                    if (i + k < input.size() && input.get(i).charAt(j) == '#'
                            && input.get(i + k).charAt(j) == '#'
                            && input.get(i).charAt(j + k) == '#'
                            && input.get(i + k).charAt(j + k) == '#') {
                        List<List<Integer>> thisSquare = new ArrayList<>(List.of(
                                new ArrayList<>(List.of(i, j)),
                                new ArrayList<>(List.of(i + k, j)),
                                new ArrayList<>(List.of(i, j + k)),
                                new ArrayList<>(List.of(i + k, j + k))
                        ));

                        //System.out.println("found one");

                        if (!foundSquares.contains(thisSquare)) {
                            foundSquares.add(thisSquare);
                            //System.out.println("& added it");
                        }

                    }
                }
                //System.out.println();
            }
            //System.out.println();
        }

        System.out.println("num squares: " + foundSquares.size());
    }
}