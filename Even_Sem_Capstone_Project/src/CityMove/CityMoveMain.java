package CityMove;

import java.util.Scanner;

/*
CityMoveMain
Menu driven orchestration
*/

public class CityMoveMain {

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

PassengerRegistry registry = new PassengerRegistry();
PassengerQueue queue = new PassengerQueue();
BusRotation rotation = new BusRotation();
AdminStack admin = new AdminStack();
IncidentHandler incidents = new IncidentHandler();
RouteManager routes = new RouteManager();
RouteSorter sorter = new RouteSorter();

while(true){

System.out.println("\n== CityMove Transport System ==\n");
System.out.println("1 Validate & Board Passenger");
System.out.println("2 Next Bus Arrival");
System.out.println("3 Report Incident");
System.out.println("4 Admin Panel");
System.out.println("5 Search Route");
System.out.println("6 Show Shortest Route");
System.out.println("7 Exit");

int choice = sc.nextInt();
sc.nextLine();

switch(choice){

    case 1:

        System.out.print("Enter PassID: ");
        String id = sc.next();

        Passenger p = registry.validatePassenger(id);

        if(p != null)
            queue.boardPassenger(p);
        else
            System.out.println("Invalid pass");

        break;

    case 2:

        System.out.println("Next bus route: " + rotation.nextBus());

        break;

    case 3:

        System.out.print("Enter Passenger Name: ");
        String pname = sc.nextLine();

        System.out.print("Describe the incident: ");
        String desc = sc.nextLine();

        System.out.print("Enter Priority (1=High 2=Medium 3=Low): ");
        int priority = sc.nextInt();

        System.out.print("Is this a complaint? (true/false): ");
        boolean complaint = sc.nextBoolean();

        incidents.recordIncident(pname,desc,priority,complaint);
        incidents.showStats();

        break;

    case 4:

        boolean adminRunning = true;

        while(adminRunning){

            System.out.println("\n= Admin Panel =\n");
            System.out.println("1 Add Passenger");
            System.out.println("2 Remove Passenger");
            System.out.println("3 Remove Route");
            System.out.println("4 Display Passenger Registry");
            System.out.println("5 Add Route");
            System.out.println("6 Show History");
            System.out.println("7 Handle Incident");
            System.out.println("8 Exit Admin Panel");

            int adminChoice = sc.nextInt();

            switch(adminChoice){

                case 1:

                    System.out.print("Enter Passenger ID: ");
                    String newId = sc.next();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Route: ");
                    int route = sc.nextInt();

                    registry.addPassenger(newId,name,route);
                    admin.recordAction("ADD_PASSENGER " + newId);

                    break;

                case 2:

                    System.out.print("Enter Passenger ID to remove: ");
                    String rid = sc.next();

                    registry.removePassenger(rid);
                    admin.recordAction("REMOVE_PASSENGER " + rid);

                    break;

                case 3:

                    System.out.print("Enter Route to remove: ");
                    int rcode = sc.nextInt();

                    routes.removeRoute(rcode);
                    admin.recordAction("REMOVE_ROUTE " + rcode);

                    break;

                case 4:

                    registry.displayRegistry();

                    break;

                case 5:

                    System.out.print("Enter Route Code: ");
                    int code = sc.nextInt();

                    System.out.print("Enter Stops (A-B-C format): ");
                    String stops = sc.next();

                    System.out.print("Enter Distance: ");
                    int dist = sc.nextInt();

                    System.out.print("Enter Occupancy: ");
                    int occ = sc.nextInt();

                    routes.addRoute(code,stops,dist,occ);
                    admin.recordAction("ADD_ROUTE " + code);

                    break;

                case 6:

                    admin.showHistory();

                    break;

                case 7:
                	incidents.handleIncident();
                	
                	break;

                case 8:

                    adminRunning = false;

                    break;

                default:

                    System.out.println("Invalid admin option");

            }

        }

        break;

    case 5:

        System.out.print("Route code: ");
        int code = sc.nextInt();

        Route r = routes.searchRoute(code);

        if(r != null)
            System.out.println(r);
        else
            System.out.println("Route not found");

        break;

    case 6:

        sorter.findShortestRoute(routes.getRoutes());

        break;

    case 7:

        System.out.println("Exiting CityMove System...");
        System.exit(0);

    default:

        System.out.println("Invalid choice");

}

}

}

}
