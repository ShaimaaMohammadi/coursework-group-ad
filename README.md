# Example code

config setup automatic

create payload smallPackage (mass = 1.5)
create payload largePackage (mass = 5.0)

create drone deliveryDrone1 (
    name = "droneA"
    mass = 1.0
    speed = 10.0
    energy = 150.0
    start = (4 4 5)
    end = (3 1 1)
    payload = smallPackage
)

create drone deliveryDrone2 (
    name = "droneB"
    mass = 2.0
    speed = 10.0
    energy = 320.0
    start = (2 2 4)
    end = (5 4 4)
    payload = largePackage    
)

create map myMap (
    area = (6 6 6)
)

create obstacle myBuilding (
    ( 1 1 1 )
    ( 2 2 2 )
    ( 3 3 3 )
)

run environment (
    map = myMap
    obstacles = [ myBuilding ]
    drones = [ deliveryDrone1, deliveryDrone2 ]
)

print stats for drones [ deliveryDrone1, deliveryDrone2 ]