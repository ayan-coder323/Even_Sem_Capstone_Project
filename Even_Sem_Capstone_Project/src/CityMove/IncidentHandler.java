package CityMove;

import java.util.PriorityQueue;

/*
IncidentHandler
DSA: PriorityQueue (Min Heap)

Insertion  -> O(log n)
Removal    -> O(log n)
Peek       -> O(1)

Incidents are prioritized by user selected priority.
*/

class Incident implements Comparable<Incident>{

String passengerName;
String description;
int priority;
boolean complaint;

Incident(String passengerName,String description,int priority,boolean complaint){

    this.passengerName = passengerName;
    this.description = description;
    this.priority = priority;
    this.complaint = complaint;
}

public int compareTo(Incident other){

    return this.priority - other.priority;
}

public String toString(){

    return "Passenger: "+passengerName+
           " | Incident: "+description+
           " | Priority: "+priority+
           " | Complaint: "+complaint;
}

}

public class IncidentHandler {

PriorityQueue<Incident> pq;

int complaintCount = 0;
int totalIncidents = 0;

public IncidentHandler(){

    pq = new PriorityQueue<>();
}

// Record new incident
public void recordIncident(String name,String desc,int priority,boolean complaint){

    Incident i = new Incident(name,desc,priority,complaint);

    pq.offer(i);

    totalIncidents++;

    if(complaint)
        complaintCount++;

    System.out.println("\nIncident Recorded Successfully:");
    System.out.println(i);
}

// Show highest priority incident
public void handleIncident(){

    if(pq.isEmpty()){
        System.out.println("No incidents recorded.");
        return;
    }

    Incident i = pq.poll();

    System.out.println("\nHandling Incident:");
    System.out.println(i);
}

// Show stats
public void showStats(){

    System.out.println("\nTotal Incidents: "+totalIncidents);
    System.out.println("Complaints Recorded: "+complaintCount);
}

}
