from node import Node3
from grid_utilities import set_environment
from astar_3d import a_star
import visualization as vis


grid_sizes = (5, 5, 5)

obstacles = [(1, 1, 1), (2, 2, 2), (3, 3, 3)]

env = set_environment(grid_sizes, obstacles)

start = Node3(0, 0, 0)
goal = Node3(4, 3, 4)

path = a_star(start, goal, env, grid_sizes)

vis.visualise_route(env, start, goal, path, "3d")
