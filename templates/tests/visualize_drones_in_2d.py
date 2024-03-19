from grid_utilities import set_environment
import astar_2d as astar
from visualization import visualize_multiple_2d

import matplotlib

matplotlib.use('Qt5Agg')

grid_sizes = (7, 7)
obstacles = [(1, 1), (2, 2), (3, 3), (4, 2), (3, 4), (3, 1), (2, 5), (1, 5), (0, 3), (4, 0)]

starts = [(0, 0), (5, 6), (6, 6)]
goals = [(4, 1), (1, 2), (6, 0)]

env = set_environment(grid_sizes, obstacles)

paths = astar.calculate_many_paths(starts, goals, env, grid_sizes)

visualize_multiple_2d(grid_sizes, obstacles, starts, goals, paths)
