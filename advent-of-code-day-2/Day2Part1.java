import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day2Part1 {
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
        int total = 0;

        for (int i = 0; i < input.length(); i++) {
            char nextWaypoint = input.charAt(i);
            int nextWaypointIndex = waypoints.indexOf(nextWaypoint);

            waypoints = waypoints.substring(nextWaypointIndex + 1) + waypoints.substring(0, nextWaypointIndex + 1);
            total += nextWaypointIndex + 1;
        }

        System.out.println(total);
    }
}