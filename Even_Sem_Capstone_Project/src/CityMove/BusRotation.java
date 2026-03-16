package CityMove;

import java.util.LinkedList;
import java.util.Queue;

/*
BusRotation
DSA: Circular Queue
Time Complexity -> O(1)
*/

public class BusRotation {

Queue<Integer> buses;

public BusRotation(){

    buses = new LinkedList<>();

    buses.offer(101);
    buses.offer(102);
    buses.offer(103);
}

public int nextBus(){

    int bus = buses.poll();

    buses.offer(bus);

    return bus;
}

}
