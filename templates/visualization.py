import matplotlib
import matplotlib.pyplot as plt
import matplotlib.ticker as ticker
from mpl_toolkits.mplot3d.art3d import Poly3DCollection
import numpy as np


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
    fig = plt.figure()
    ax = fig.add_subplot(111, projection='3d')
    grid_size = len(grid)

    # Plotting obstacles as cubes
    obstacle_indices = np.where(grid == 0)
    for x, y, z in zip(*obstacle_indices):
        draw_cube(ax, (x + 0.5, y + 0.5, z + 0.5), size=1, )  # +0.5 to center cube in grid cell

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
