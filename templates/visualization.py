import matplotlib
import matplotlib.pyplot as plt
import matplotlib.ticker as ticker
import matplotlib.colors as mcolors
from mpl_toolkits.mplot3d.art3d import Poly3DCollection
from matplotlib.animation import FuncAnimation
import numpy as np
from collections import namedtuple

Node3 = namedtuple('Node3', 'x y z')
Node2 = namedtuple('Node2', 'x y')

matplotlib.use('Qt5Agg')


def visualize_3d_route(grid, start, goal, path):
    """Visualizes the 3D grid, the obstacles, the start and goal points, and the path."""
    fig = plt.figure()
    ax = fig.add_subplot(111, projection='3d')

    # Plotting obstacles as black dots
    obstacle_x, obstacle_y, obstacle_z = np.where(grid == 0)
    ax.scatter(obstacle_x, obstacle_y, obstacle_z, color='black', label='Obstacles')

    # Plotting the start and goal
    ax.scatter(start.x, start.y, start.z, color='green', s=100, label='Start')
    ax.scatter(goal.x, goal.y, goal.z, color='red', s=100, label='Goal')

    # Plotting the path
    if path:
        px, py, pz = zip(*[(p.x, p.y, p.z) for p in path])
        ax.plot(px, py, pz, color='blue', linewidth=2, label='Path')

    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.set_zlabel('Z')
    ax.xaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.yaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.zaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.legend()

    plt.show()


def draw_cube(ax, center, size=1):
    """Draws a cube with a given size and center position."""
    o = size / 2.0  # offset
    x, y, z = center
    vertices = [
        [x - o, y - o, z - o], [x + o, y - o, z - o], [x + o, y + o, z - o], [x - o, y + o, z - o],  # Bottom
        [x - o, y - o, z + o], [x + o, y - o, z + o], [x + o, y + o, z + o], [x - o, y + o, z + o]   # Top
    ]
    faces = [
        [vertices[0], vertices[1], vertices[2], vertices[3]],  # Bottom
        [vertices[4], vertices[5], vertices[6], vertices[7]],  # Top
        [vertices[0], vertices[1], vertices[5], vertices[4]],  # Side
        [vertices[2], vertices[3], vertices[7], vertices[6]],  # Side
        [vertices[1], vertices[2], vertices[6], vertices[5]],  # Side
        [vertices[0], vertices[3], vertices[7], vertices[4]]   # Side
    ]
    ax.add_collection3d(Poly3DCollection(faces, facecolors='black', linewidths=0.5, edgecolors='r', alpha=0, zorder=-1))


def visualize_3d_cubed(grid, start, goal, path):
    start = Node3(start[0], start[1], start[2])
    goal = Node3(goal[0], goal[1], goal[2])

    fig = plt.figure()
    ax = fig.add_subplot(111, projection='3d')

    # Plotting obstacles as cubes
    obstacle_indices = np.where(grid == 0)
    for x, y, z in zip(*obstacle_indices):
        draw_cube(ax, (x + 0.5, y + 0.5, z + 0.5), size=1)  # +0.5 to center cube in grid cell

    # Plotting the start and goal with larger dots for visibility
    ax.scatter(start.x + 0.5, start.y + 0.5, start.z + 0.5, color='green', s=100, label='Start')
    ax.scatter(goal.x + 0.5, goal.y + 0.5, goal.z + 0.5, color='red', s=100, label='Goal')

    # Plotting the path
    if path:
        px, py, pz = zip(*[(p.x + 0.5, p.y + 0.5, p.z + 0.5) for p in path])
        ax.plot(px, py, pz, color='blue', linewidth=2, label='Path', zorder=5)

    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.set_zlabel('Z')
    ax.xaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.yaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.zaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.legend()

    plt.show()


def visualize_2d_route(grid, start, goal, path):
    start = Node2(start[0], start[1])
    goal = Node2(goal[0], goal[1])
    fig, ax = plt.subplots()

    # Plotting the grid
    cmap = mcolors.ListedColormap(['white', 'black'])
    ax.imshow(np.transpose(grid), cmap=cmap)

    # Plotting obstacles
    # Note: This step may be redundant with imshow if your grid already represents obstacles.

    # Plotting the start and goal
    ax.plot(start.x, start.y, "go", label='Start')  # green dot
    ax.plot(goal.x, goal.y, "ro", label='Goal')  # red dot

    # Plotting the path
    if path:
        px, py = zip(*[(p.x, p.y) for p in path])
        ax.plot(px, py, "b-", linewidth=2, label='Path')  # blue line for path

    # Setting up the plot
    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.xaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.yaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    plt.gca().invert_yaxis()
    ax.legend()

    plt.show()


def visualise_route(grid, start, goal, path):
    if path is None or not path:
        print("No possible path found for the drone")
        return

    mode = grid.ndim

    if mode == 2:
        visualize_2d_route(grid, start, goal, path)
    elif mode == 3:
        visualize_3d_cubed(grid, start, goal, path)


def visualise_env_2d(grid):
    fig, ax = plt.subplots()

    # Plotting the grid
    cmap = mcolors.ListedColormap(['white', 'black'])
    ax.imshow(np.transpose(grid), cmap=cmap)

    # Setting up the plot
    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.xaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    ax.yaxis.set_major_locator(ticker.MaxNLocator(integer=True))
    plt.gca().invert_yaxis()

    plt.show()


def visualise_env_3d(grid):
    fig = plt.figure()
    ax = fig.add_subplot(111, projection='3d')

    obstacle_indices = np.where(grid == 0)
    for x, y, z in zip(*obstacle_indices):
        draw_cube(ax, (x + 0.5, y + 0.5, z + 0.5), size=1)  # +0.5 to center cube in grid cell

    ax.set_xlim([0, grid.shape[0]])
    ax.set_ylim([0, grid.shape[1]])
    ax.set_zlim([0, grid.shape[2]])

    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.set_zlabel('Z')

    plt.show()


def visualise_env(grid):
    mode = grid.ndim

    if mode == 2:
        visualise_env_2d(grid)
    elif mode == 3:
        visualise_env_3d(grid)


def setup_multiple_vis_2d(ax, grid_sizes, obstacles, starts, goals):
    ax.set_xlim(-1, grid_sizes[1])
    ax.set_ylim(-1, grid_sizes[0])
    plt.grid()

    for obs in obstacles:
        ax.plot(obs[1], obs[0], 'ks', markersize=10)  # Obstacle
    for start in starts:
        ax.plot(start[1], start[0], 'go', markersize=10)  # Start point
    for goal in goals:
        ax.plot(goal[1], goal[0], 'rx', markersize=10)  # Goal point


def init_2d(drones, drone_labels):
    """Initialization function for the animation."""
    for drone in drones:
        drone.set_data([], [])
    for label in drone_labels:
        label.set_position((-1, -1))  # Move labels out of view initially
    return drones + drone_labels


def update_multiple_2d(frame, paths, drones, drone_labels):
    """Update function for the animation."""
    for i, (path, drone) in enumerate(zip(paths, drones)):
        if frame < len(path):
            x, y = path[frame][1], path[frame][0]
            drone.set_data([x], [y])  # Update drone position
            drone_labels[i].set_position((x, y))  # Update drone label position
        else:
            x, y = path[-1][1], path[-1][0]
            drone.set_data([x], [y])  # Keep drone at final position
            drone_labels[i].set_position((x, y))
    return drones + drone_labels


def visualize_multiple_2d(grid_sizes, obstacles, starts, goals, paths, setup_visualization_func=setup_multiple_vis_2d, update_func=update_multiple_2d, init_func=init_2d):
    fig, ax = plt.subplots()  # Figure and Axes for plotting

    # Initialize drone positions for plotting
    drones = [ax.plot([], [], 'bo', markersize=8)[0] for _ in starts]

    # Initialize text annotations for each drone
    drone_labels = [ax.text(start[1], start[0], f'{i+1}', color='white', ha='center', va='center') for i, start in enumerate(starts)]

    setup_visualization_func(ax, grid_sizes, obstacles, starts, goals)  # Prepare the visualization setup

    max_length = max(len(path) for path in paths)  # Determine the longest path

    # Create the animation
    ani = FuncAnimation(fig, update_func, fargs=(paths, drones, drone_labels), frames=max_length, init_func=lambda: init_func(drones, drone_labels), blit=True, interval=500, repeat=False)

    plt.show()  # Display the animation


def setup_multiple_vis_3d(ax, grid_sizes, obstacles, starts, goals):
    """Set up the initial visualization environment for 3D."""
    ax.set_xlim(-1, grid_sizes[1])
    ax.set_ylim(-1, grid_sizes[0])
    ax.set_zlim(-1, grid_sizes[2])

    ax.set_xlabel('X')
    ax.set_ylabel('Y')
    ax.set_zlabel('Z')

    # Plot obstacles, start points, and goal points in 3D
    for obs in obstacles:
        ax.scatter(obs[1], obs[0], obs[2], c='k', marker='s')  # Obstacle
    for start in starts:
        ax.scatter(start[1], start[0], start[2], c='g', marker='o')  # Start point
    for goal in goals:
        ax.scatter(goal[1], goal[0], goal[2], c='r', marker='x')  # Goal point


def init_3d(drones, drone_labels):
    """Initialization function for the animation in 3D."""
    for drone in drones:
        drone.set_data([], [])
        drone.set_3d_properties([])
    for label in drone_labels:
        label.set_position((-1, -1))  # Move labels out of view initially
    return drones + drone_labels


def update_multiple_3d(frame, paths, drones, drone_labels):
    """Update function for the 3D animation."""
    for i, (path, drone) in enumerate(zip(paths, drones)):
        if frame < len(path):
            x, y, z = path[frame][1], path[frame][0], path[frame][2]
            drone.set_data([x], [y])  # Update drone position
            drone.set_3d_properties([z])  # Update drone height
            drone_labels[i].set_position((x, y))  # Update drone label position
            drone_labels[i].set_3d_properties(z, zdir='z')  # Update label height
        else:
            x, y, z = path[-1][1], path[-1][0], path[-1][2]
            drone.set_data([x], [y])  # Keep drone at final position
            drone.set_3d_properties([z])
            drone_labels[i].set_position((x, y))
            drone_labels[i].set_3d_properties(z, zdir='z')
    return drones + drone_labels


def visualize_multiple_3d(grid_sizes, obstacles, starts, goals, paths):
    fig = plt.figure()
    ax = fig.add_subplot(111, projection='3d')  # 3D Axes

    # Initialize drone positions for plotting in 3D
    drones = [ax.plot([], [], [], 'bo', markersize=8)[0] for _ in starts]

    # Initialize text annotations for each drone in 3D
    drone_labels = [ax.text(start[1], start[0], start[2], f'{i + 1}', color='white', ha='center', va='center') for
                    i, start in enumerate(starts)]

    setup_multiple_vis_3d(ax, grid_sizes, obstacles, starts, goals)  # Prepare the visualization setup

    max_length = max(len(path) for path in paths)  # Determine the longest path

    # Create the animation for 3D
    ani = FuncAnimation(fig, update_multiple_3d, fargs=(paths, drones, drone_labels), frames=max_length,
                        init_func=lambda: init_3d(drones, drone_labels), blit=False, interval=500, repeat=False)

    plt.show()  # Display the animation


def filter_drones_with_paths(starts, goals, paths):
    valid_starts, valid_goals, valid_paths = [], [], []
    for idx, path in enumerate(paths):
        if path is None:
            print(f"No possible path found for drone with start {starts[idx]} and goal {goals[idx]}.")
        else:
            valid_starts.append(starts[idx])
            valid_goals.append(goals[idx])
            valid_paths.append(path)

    return valid_starts, valid_goals, valid_paths


def select_visualization_mode(grid_sizes, obstacles, starts, goals, paths):
    mode = len(grid_sizes)
    if mode == 2:
        visualize_multiple_2d(grid_sizes, obstacles, starts, goals, paths)
    elif mode == 3:
        visualize_multiple_3d(grid_sizes, obstacles, starts, goals, paths)


def visualize_multiple(grid_sizes, obstacles, starts, goals, paths):
    if paths is None or not paths:
        print("No possible path found for any drone")
        return

    valid_starts, valid_goals, valid_paths = filter_drones_with_paths(starts, goals, paths)

    if not valid_paths:
        print("No drones have valid paths after filtering")
        return

    select_visualization_mode(grid_sizes, obstacles, valid_starts, valid_goals, valid_paths)
