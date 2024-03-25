from grid_utilities import set_environment
import astar_3d as astar
from visualization import visualize_multiple


grid_sizes = (5,5,5)
starts = [(1,1,2),(5,1,1)] 
goals = [(4,4,4),(3,2,1)] 
obstacles = [(1,1,1),(2,2,2),(3,3,3)]        					
env = set_environment(grid_sizes, obstacles)

paths = astar.calculate_many_paths(starts, goals, env, grid_sizes)
visualize_multiple_3d(grid_sizes, obstacles, starts, goals, paths)