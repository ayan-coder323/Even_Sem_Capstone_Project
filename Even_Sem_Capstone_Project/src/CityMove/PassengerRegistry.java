package CityMove;

import java.util.HashMap;

/*
PassengerRegistry
DSA: HashMap
Lookup -> O(1)
Insert -> O(1)
Remove -> O(1)
*/

class Passenger {

String passID;
String name;
int routeCode;

Passenger(String passID,String name,int routeCode){
    this.passID=passID;
    this.name=name;
    this.routeCode=routeCode;
}

public String toString(){
    return passID+" | "+name+" | Route "+routeCode;
}

}

public class PassengerRegistry {

HashMap<String,Passenger> registry;

public PassengerRegistry(){

    registry = new HashMap<>();

    registry.put("P001", new Passenger("P001","Alice",101));
    registry.put("P002", new Passenger("P002","Bob",102));
    registry.put("P003", new Passenger("P003","Charlie",101));
}

// Validate passenger
public Passenger validatePassenger(String id){

    return registry.get(id);
}

// Add passenger
public void addPassenger(String id,String name,int route){

    if(registry.containsKey(id)){
        System.out.println("Passenger already exists.");
        return;
    }

    Passenger p = new Passenger(id,name,route);
    registry.put(id,p);

    System.out.println("Passenger added successfully.");
}

// Remove passenger
public void removePassenger(String id){

    if(registry.containsKey(id)){
        registry.remove(id);
        System.out.println("Passenger removed.");
    }
    else{
        System.out.println("Passenger not found.");
    }
}

public void displayRegistry(){


if(registry.isEmpty()){
    System.out.println("Passenger registry is empty.");
    return;
}

System.out.println("\nPassenger Registry:");
System.out.println("-------------------");

for(Passenger p : registry.values()){
    System.out.println(p);
}

}

}
