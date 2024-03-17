from grid_utilities import set_environment
from astar_2d import a_star
import visualization as vis


grid_sizes = (6, 7)

obstacles = [(1, 1), (2, 2), (3, 3), (4, 2), (3, 4), (3, 1), (2, 5), (1, 5), (0, 3), (4, 0)]

env = set_environment(grid_sizes, obstacles)

start = (0, 0)
goal = (4, 1)

path = a_star(start, goal, env, grid_sizes)

vis.visualise_route(env, start, goal, path, "2d")
