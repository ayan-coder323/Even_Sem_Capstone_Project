package CityMove;

import java.util.*;

/*
RouteManager
DSA: Binary Search on sorted route list
*/

class Route {

int routeCode;
String stops;
int distance;
int occupancy;

Route(int routeCode,String stops,int distance,int occupancy){
    this.routeCode=routeCode;
    this.stops=stops;
    this.distance=distance;
    this.occupancy=occupancy;
}

public String toString(){
    return "Route "+routeCode+" | "+stops+" | "+distance+"km | Occ:"+occupancy;
}

}

public class RouteManager {

ArrayList<Route> routes;

public RouteManager(){

    routes = new ArrayList<>();

    routes.add(new Route(101,"A-B-C",15,70));
    routes.add(new Route(102,"X-Y-Z",10,50));
    routes.add(new Route(103,"P-Q-R-S",22,90));

    routes.sort(Comparator.comparingInt(r -> r.routeCode));
}

// Binary Search
public Route searchRoute(int code){

    int left=0;
    int right=routes.size()-1;

    while(left<=right){

        int mid=(left+right)/2;

        if(routes.get(mid).routeCode==code)
            return routes.get(mid);

        if(routes.get(mid).routeCode<code)
            left=mid+1;
        else
            right=mid-1;
    }

    return null;
}

// Add new route
public void addRoute(int code,String stops,int distance,int occupancy){

    if(searchRoute(code)!=null){
        System.out.println("Route already exists.");
        return;
    }

    Route r = new Route(code,stops,distance,occupancy);

    routes.add(r);

    routes.sort(Comparator.comparingInt(rt -> rt.routeCode));

    System.out.println("Route added successfully.");
}

// Remove route
public void removeRoute(int code){

    Iterator<Route> it = routes.iterator();

    while(it.hasNext()){

        Route r = it.next();

        if(r.routeCode == code){
            it.remove();
            System.out.println("Route removed successfully.");
            return;
        }
    }

    System.out.println("Route not found.");
}

public ArrayList<Route> getRoutes(){
    return routes;
}

}
