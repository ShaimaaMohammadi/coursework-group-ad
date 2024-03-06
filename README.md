Example Output 

create map myMap (
    x = 200
    y = 300
    z = 150
)

create drone myDrone {
    speed = 100
    weight = 2
    lift = 6
    energy = 49
}

create obstacles myBuilding (
    [ 45,68, 1 ]
    [ 45,68, 2 ]
    [ 45,68, 3 ]
)

create environment myEnv (
    map = myMap
    obstacles = [ myBuilding ]
    drones = [ myDrone ]    
)


remove myDrone from myEnv
remove myBuilding from myEnv

add myDrone to myEnv
add myBuilding to myEnv



