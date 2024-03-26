import statistics as stat
from grid_utilities import set_environment
from astar import calculate_many_paths
from visualization import visualize_multiple
grid_sizes = (5,5,5)
starts = [(1,1,2),(5,1,1)] 
goals = [(4,4,4),(3,2,1)] 
obstacles = [(1,1,1),(2,2,2),(3,3,3),(1,1,1),(2,2,2),(3,3,3)]        					
env = set_environment(grid_sizes, obstacles)

paths = calculate_many_paths(starts, goals, env, grid_sizes)
drones = [
    ("drone_A", 100.0, 25.0, 6.0),
    ("drone_B", 100.0, 2.0, 6.0)
]
print_stat = [ "drone_A","drone_B"]
				
stat.print_some_drones_statistics_by_name(drones, paths, print_stat)		

visualize_multiple(grid_sizes, obstacles, starts, goals, paths)