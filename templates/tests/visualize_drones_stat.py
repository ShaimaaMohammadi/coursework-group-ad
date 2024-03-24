from grid_utilities import set_environment
from astar import calculate_many_paths
from visualization import visualize_multiple
import statistics as stat

drones = [
    ("name1", 0.5, 6, 40),
    ("name2", 0.5, 10, 30),
    ("name3", 0.5, 10, 30)
]

print_stat = ["name1", "name3"]

grid_sizes = (7, 7, 7)
obstacles = [(1, 1, 2), (2, 2, 1), (3, 3, 3), (4, 2, 2), (3, 4, 4), (3, 1, 1), (2, 5, 2), (1, 5, 3), (0, 3, 3), (4, 0, 1)]

starts = [(0, 0, 0), (5, 6, 4), (6, 6, 6)]
goals = [(4, 1, 3), (1, 2, 2), (6, 0, 6)]


env = set_environment(grid_sizes, obstacles)

paths = calculate_many_paths(starts, goals, env, grid_sizes)

stat.print_some_drones_statistics_by_name(drones, paths, print_stat)

visualize_multiple(grid_sizes, obstacles, starts, goals, paths)
