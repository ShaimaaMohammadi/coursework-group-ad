import heapq
from collections import namedtuple

Node3 = namedtuple('Node3', 'x y z')


def heuristic(node, goal):
    return ((node.x - goal.x) ** 2 + (node.y - goal.y) ** 2 + (node.z - goal.z) ** 2) ** 0.5


def get_neighbors(node, grid, grid_size):
    directions = [
        (0, 0, 1), (0, 0, -1),  # Forward & Backward
        (0, 1, 0), (0, -1, 0),  # Up & Down
        (1, 0, 0), (-1, 0, 0)   # Right & Left
    ]
    return [Node3(node.x + dx, node.y + dy, node.z + dz) for dx, dy, dz in directions if
            0 <= node.x + dx < grid_size[0] and 0 <= node.y + dy < grid_size[1] and 0 <= node.z + dz < grid_size[2] and
            grid[node.x + dx][node.y + dy][node.z + dz] != 0]


def reconstruct_path(came_from, current):
    path = []
    while current in came_from:
        path.append(current)
        current = came_from[current]
    path.append(current)  # Add the start node
    path.reverse()
    return path


def a_star(start, goal, grid, grid_size):
    start = Node3(start[0], start[1], start[2])
    goal = Node3(goal[0], goal[1], goal[2])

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
            tentative_g_score = g_score[current] + 1  # Assuming uniform cost
            if tentative_g_score < g_score.get(neighbor, float('inf')):
                came_from[neighbor] = current
                g_score[neighbor] = tentative_g_score
                f_score[neighbor] = tentative_g_score + heuristic(neighbor, goal)
                if neighbor not in [i[1] for i in open_set]:
                    heapq.heappush(open_set, (f_score[neighbor], neighbor))

    return None


def calculate_many_paths(starts, goals, env, grid_sizes):
    return [a_star(start, goal, env, grid_sizes) for start, goal in zip(starts, goals)]
