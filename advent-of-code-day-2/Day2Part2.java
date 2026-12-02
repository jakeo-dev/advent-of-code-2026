import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day2Part2 {
    public static void main(String[] args) {
        /* read file */
        String input = "";
        try (BufferedReader br = new BufferedReader(new FileReader("./advent-of-code-day-2/input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                input += line;
            }
        } catch (IOException e) {
            System.out.println("error reading file");
        }
        /* * * * */

        String waypoints = "oygbvr";

        Map<Character, Long> waypointCounts = new HashMap<>();
        for (int w = 0; w < waypoints.length(); w++) {
            Pattern pattern = Pattern.compile(String.valueOf(waypoints.charAt(w)), Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(input);
            long numMatches = matcher.results().count();
            waypointCounts.put(waypoints.charAt(w), numMatches);
        }

        String rearrangedInput =
                "r".repeat(waypointCounts.get('r').intValue())
                        + "v".repeat(waypointCounts.get('v').intValue())
                        + "b".repeat(waypointCounts.get('b').intValue())
                        + "g".repeat(waypointCounts.get('g').intValue())
                        + "y".repeat(waypointCounts.get('y').intValue())
                        + "o".repeat(waypointCounts.get('o').intValue());
        //System.out.println(rearrangedInput);

        int total = 0;

        for (int i = 0; i < rearrangedInput.length(); i++) {
            char nextWaypoint = rearrangedInput.charAt(i);
            int nextWaypointIndex = waypoints.indexOf(nextWaypoint);

            waypoints = waypoints.substring(nextWaypointIndex + 1) + waypoints.substring(0, nextWaypointIndex + 1);
            total += nextWaypointIndex + 1;
        }

        System.out.println(total);
    }
}