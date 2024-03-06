import numpy as np

def create_grid(grid_size):
    return np.ones((grid_size, grid_size, grid_size))


def set_obstacles(grid, obstacles):
    for obstacle in obstacles:
        x, y, z = obstacle
        if 0 <= x < grid.shape[0] and 0 <= y < grid.shape[1] and 0 <= z < grid.shape[2]:
            grid[x, y, z] = 0  # Mark the cell as an obstacle