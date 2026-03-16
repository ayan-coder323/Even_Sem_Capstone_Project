package CityMove;

import java.util.LinkedList;
import java.util.Queue;

/*
PassengerQueue
DSA: Queue (FIFO)

Enqueue -> O(1)
Dequeue -> O(1)
*/

public class PassengerQueue {

Queue<Passenger> queue;

public PassengerQueue(){

    queue = new LinkedList<>();
}

public void boardPassenger(Passenger p){

    queue.offer(p);

    System.out.println("Passenger added to boarding queue.");
}

public Passenger nextPassenger(){

    return queue.poll();
}

}
