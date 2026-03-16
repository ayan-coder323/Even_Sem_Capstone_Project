package CityMove;

import java.util.*;

/*
RouteSorter
DSA: Sorting

Time Complexity
Sorting -> O(n log n)
Finding shortest route -> O(n)
*/

public class RouteSorter {


// Sort routes by distance
public void sortByDistance(ArrayList<Route> routes){

    Collections.sort(routes, Comparator.comparingInt(r -> r.distance));

    System.out.println("\nRoutes sorted by distance:");

    for(Route r : routes)
        System.out.println(r);
}

// Sort routes by occupancy
public void sortByOccupancy(ArrayList<Route> routes){

    Collections.sort(routes, Comparator.comparingInt(r -> r.occupancy));

    System.out.println("\nRoutes sorted by occupancy:");

    for(Route r : routes)
        System.out.println(r);
}

// Find shortest route
public void findShortestRoute(ArrayList<Route> routes){

    if(routes.isEmpty()){
        System.out.println("No routes available.");
        return;
    }

    Route shortest = routes.get(0);

    for(Route r : routes){

        if(r.distance < shortest.distance)
            shortest = r;
    }

    // count stops
    int stopCount = shortest.stops.split("-").length;

    System.out.println("\nShortest Route Details");
    System.out.println("----------------------");
    System.out.println("Route Code: " + shortest.routeCode);
    System.out.println("Stops: " + shortest.stops);
    System.out.println("Number of Stops: " + stopCount);
    System.out.println("Distance: " + shortest.distance + " km");
    System.out.println("Occupancy: " + shortest.occupancy);
}
}
