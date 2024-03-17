from grid_utilities import set_environment
import visualization as vis


grid_sizes = (6, 7)

obstacles = [(1, 1), (2, 2), (3, 3), (4, 2), (3, 4), (3, 1), (2, 5), (1, 5), (0, 3), (4, 0)]

env = set_environment(grid_sizes, obstacles)

vis.visualise_env(env, "2d")
