import heapq
from collections import namedtuple

Node2 = namedtuple('Node2', 'x y')


def heuristic(node, goal):
    """Calculate the heuristic based on Euclidean distance for 2D space."""
    return ((node.x - goal.x) ** 2 + (node.y - goal.y) ** 2) ** 0.5


def get_neighbors(node, grid, grid_size):
    directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]  # Up, Down, Left, Right
    neighbors = []
    for dx, dy in directions:
        nx, ny = node.x + dx, node.y + dy
        if 0 <= nx < grid_size[0] and 0 <= ny < grid_size[1] and grid[nx][ny] != 0:
            neighbors.append(Node2(nx, ny))
    return neighbors


def reconstruct_path(came_from, current):
    """Reconstruct the path from the came_from map."""
    path = []
    while current in came_from:
        path.append(current)
        current = came_from[current]
    path.append(current)  # Add the start node
    path.reverse()
    return path


def a_star(start, goal, grid, grid_size):
    start = Node2(start[0], start[1])
    goal = Node2(goal[0], goal[1])

    open_set = []
    heapq.heappush(open_set, (0, start))
    came_from = {}
    g_score = {start: 0}
    f_score = {start: heuristic(start, goal)}

    while open_set:
        _, current = heapq.heappop(open_set)

        if current == goal:
            return reconstruct_path(came_from, current)

        for neighbor in get_neighbors(current, grid, grid_size):
            tentative_g_score = g_score[current] + 1  # Assuming uniform cost for simplicity
            if tentative_g_score < g_score.get(neighbor, float('inf')):
                came_from[neighbor] = current
                g_score[neighbor] = tentative_g_score
                f_score[neighbor] = tentative_g_score + heuristic(neighbor, goal)
                if all(neighbor != item[1] for item in open_set):
                    heapq.heappush(open_set, (f_score[neighbor], neighbor))

    return None

def calculate_many_paths(starts, goals, env, grid_sizes):
    return [a_star(start, goal, env, grid_sizes) for start, goal in zip(starts, goals)]
