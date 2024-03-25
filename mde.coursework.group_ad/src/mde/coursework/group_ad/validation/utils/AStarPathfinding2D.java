package mde.coursework.group_ad.validation.utils;
import java.util.*;

public class AStarPathfinding2D {
 
    private static final int[][] DIRECTIONS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}}; // Up, Down, Left, Right
 
    public static double heuristic(Node2 node, Node2 goal) {

        return Math.hypot(node.getX() - goal.getX(), node.getY() - goal.getY());

    }
 
    public static List<Node2> getNeighbors(Node2 node, int[][] grid) {

        List<Node2> neighbors = new ArrayList<>();

        for (int[] direction : DIRECTIONS) {

            int nx = node.getX() + direction[0];

            int ny = node.getY() + direction[1];

            if (0 <= nx && nx < grid.length && 0 <= ny && ny < grid[0].length && grid[nx][ny] != 0) {

                neighbors.add(new Node2(nx, ny));

            }

        }

        return neighbors;

    }
 
    public static List<Node2> reconstructPath(Map<Node2, Node2> cameFrom, Node2 current) {

        LinkedList<Node2> path = new LinkedList<>();

        for (Node2 at = current; at != null; at = cameFrom.get(at)) {

            path.addFirst(at);

        }

        return path;

    }
 
    public static List<Node2> aStar(Node2 start, Node2 goal, int[][] grid) {

        PriorityQueue<NodeEntry> openSet = new PriorityQueue<>(Comparator.comparingDouble(n -> n.fScore));

        openSet.add(new NodeEntry(0, start));

        Map<Node2, Node2> cameFrom = new HashMap<>();

        Map<Node2, Double> gScore = new HashMap<>();

        gScore.put(start, 0.0);

        Map<Node2, Double> fScore = new HashMap<>();

        fScore.put(start, heuristic(start, goal));
 
        while (!openSet.isEmpty()) {

            Node2 current = openSet.poll().node;

            if (current.equals(goal)) return reconstructPath(cameFrom, current);
 
            for (Node2 neighbor : getNeighbors(current, grid)) {

                double tentativeGScore = gScore.getOrDefault(current, Double.MAX_VALUE) + 1;

                if (tentativeGScore < gScore.getOrDefault(neighbor, Double.MAX_VALUE)) {

                    cameFrom.put(neighbor, current);

                    gScore.put(neighbor, tentativeGScore);

                    fScore.put(neighbor, tentativeGScore + heuristic(neighbor, goal));

                    openSet.add(new NodeEntry(fScore.get(neighbor), neighbor));

                }

            }

        }
 
        return Collections.emptyList();

    }
 
    private static class NodeEntry {

        double fScore;

        Node2 node;
 
        NodeEntry(double fScore, Node2 node) {

            this.fScore = fScore;

            this.node = node;

        }

    }
 
    // Assume Node2 class and its methods are defined elsewhere

}
