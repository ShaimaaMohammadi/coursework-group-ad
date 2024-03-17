import numpy as np


def create_grid(grid_sizes, shapes):
    if shapes == 2:
        return np.ones((grid_sizes[0], grid_sizes[1]))
    elif shapes == 3:
        return np.ones((grid_sizes[0], grid_sizes[1], grid_sizes[2]))


def set_obstacles_2d(env, obstacles):
    for obstacle in obstacles:
        x, y = obstacle
        if 0 <= x < env.shape[0] and 0 <= y < env.shape[1]:
            env[x, y] = 0


def set_obstacles_3d(env, obstacles):
    for obstacle in obstacles:
        x, y, z = obstacle
        if 0 <= x < env.shape[0] and 0 <= y < env.shape[1] and 0 <= z < env.shape[2]:
            env[x, y, z] = 0


def set_obstacles(env, obstacles, shapes):
    if shapes == 2:
        set_obstacles_2d(env, obstacles)
    elif shapes == 3:
        set_obstacles_3d(env, obstacles)


def set_environment(grid_sizes, obstacles):
    shapes = len(grid_sizes)

    env = create_grid(grid_sizes, shapes)
    set_obstacles(env, obstacles, shapes)

    return env

