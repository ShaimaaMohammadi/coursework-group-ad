package mde.coursework.group_ad.validation.utils;
import java.util.*;
 
public class AStarPathfinding3D {
 
    private static final int[][] DIRECTIONS = {

        {0, 0, 1}, {0, 0, -1},  // Forward & Backward

        {0, 1, 0}, {0, -1, 0},  // Up & Down

        {1, 0, 0}, {-1, 0, 0}   // Right & Left

    };
 
    public static double heuristic(Node3 node, Node3 goal) {

        return Math.sqrt(Math.pow(node.getX() - goal.getX(), 2) +

                         Math.pow(node.getY() - goal.getY(), 2) +

                         Math.pow(node.getZ() - goal.getZ(), 2));

    }
 
    public static List<Node3> getNeighbors(Node3 node, int[][][] grid) {

        List<Node3> neighbors = new ArrayList<>();

        for (int[] direction : DIRECTIONS) {

            int nx = node.getX() + direction[0];

            int ny = node.getY() + direction[1];

            int nz = node.getZ() + direction[2];

            if (0 <= nx && nx < grid.length &&

                0 <= ny && ny < grid[0].length &&

                0 <= nz && nz < grid[0][0].length &&

                grid[nx][ny][nz] != 0) {

                neighbors.add(new Node3(nx, ny, nz));

            }

        }

        return neighbors;

    }
 
    public static LinkedList<Node3> reconstructPath(Map<Node3, Node3> cameFrom, Node3 current) {

        LinkedList<Node3> path = new LinkedList<>();

        while (cameFrom.containsKey(current)) {

            path.addFirst(current);

            current = cameFrom.get(current);

        }

        path.addFirst(current);  // Add the start node

        return path;

    }
 
    public static List<Node3> aStar(Node3 start, Node3 goal, int[][][] grid) {

        PriorityQueue<NodeEntry> openSet = new PriorityQueue<>(Comparator.comparingDouble(n -> n.fScore));

        Map<Node3, Node3> cameFrom = new HashMap<>();

        Map<Node3, Double> gScore = new HashMap<>();

        Map<Node3, Double> fScore = new HashMap<>();

        openSet.add(new NodeEntry(start, 0));

        gScore.put(start, 0.0);

        fScore.put(start, heuristic(start, goal));
 
        while (!openSet.isEmpty()) {

            Node3 current = openSet.poll().node;
 
            if (current.equals(goal)) {

                return reconstructPath(cameFrom, current);

            }
 
            for (Node3 neighbor : getNeighbors(current, grid)) {

                double tentativeGScore = gScore.get(current) + 1;

                if (!gScore.containsKey(neighbor) || tentativeGScore < gScore.get(neighbor)) {

                    cameFrom.put(neighbor, current);

                    gScore.put(neighbor, tentativeGScore);

                    fScore.put(neighbor, tentativeGScore + heuristic(neighbor, goal));

                    if (openSet.stream().noneMatch(e -> e.node.equals(neighbor))) {

                        openSet.add(new NodeEntry(neighbor, fScore.get(neighbor)));

                    }

                }

            }

        }
 
        return Collections.emptyList();  // Return an empty path if no path is found

    }
 
    private static class NodeEntry {

        Node3 node;

        double fScore;
 
        NodeEntry(Node3 node, double fScore) {

            this.node = node;

            this.fScore = fScore;

        }

    }
 
    // Assume Node3 class is defined with getX(), getY(), and getZ() methods

}
 
// The Node3 class must be defined with final fields for x, y, z, a constructor, and getX(), getY(), getZ() methods.
