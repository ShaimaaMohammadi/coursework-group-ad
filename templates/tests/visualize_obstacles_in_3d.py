from grid_utilities import set_environment
import visualization as vis


grid_sizes = (7, 7, 7)

obstacles = [(1, 1, 1), (2, 2, 3), (3, 3, 3), (4, 2, 5), (3, 4, 3), (3, 1, 3), (2, 5, 0), (1, 5, 1), (0, 3, 3), (4, 0, 4)]

env = set_environment(grid_sizes, obstacles)

vis.visualise_env(env, "3d")
