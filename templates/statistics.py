G = 9.8
H = 1
F = G * H
UNIT_CONVERSION = 36


def calculate_used_energy(distance, speed, full_energy, mass):
    return mass * (F + speed ** 2 / 2) * distance / full_energy / UNIT_CONVERSION


def print_distance(name, distance):
    print(f"The flight path of the drone {name} was {str(distance)} meters.")


def print_time(name, distance, speed):
    print(f"The drone {name} completed a flight lasting {str(round(distance/speed, 2))} seconds.")


def print_used_energy(name, distance, speed, energy, mass):
    used_energy = calculate_used_energy(distance, speed, energy, mass)

    print(f"During the flight, the drone {name} consumed {str(round(used_energy, 2))}% of its battery charge.")
    if used_energy > 100:
        print(f"During the flight, the drone {name} consumed more than 100% of its battery charge.")
        print(f"In real life scenario the drone will not be able to reach the destination!!!")


def print_drone_statistic(drone, path):
    name = drone[0]

    if path is None or not path:
        print(f"No possible path found for drone {name}, no statistics available.")
        return

    mass = drone[1]
    speed = drone[2]
    energy = drone[3]

    distance = len(path) - 1

    print_distance(name, distance)
    print_time(name, distance, speed)
    print_used_energy(name, distance, speed, energy, mass)
    print()


def print_drones_statistics(drones, paths):
    for drone, path in zip(drones, paths):
        print_drone_statistic(drone, path)


def print_some_drones_statistics(drones, paths, indexes):
    selected_drones = [drones[i] for i in indexes]
    selected_paths = [paths[i] for i in indexes]

    print_drones_statistics(selected_drones, selected_paths)


def print_some_drones_statistics_by_name(drones, paths, names):
    selected_drones = [drone for drone in drones if drone[0] in names]

    selected_indices = [drones.index(drone) for drone in selected_drones]
    selected_paths = [paths[i] for i in selected_indices]

    print_drones_statistics(selected_drones, selected_paths)
