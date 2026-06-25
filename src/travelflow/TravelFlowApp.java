package travelflow;

import java.util.*;

public class TravelFlowApp {
    static Scanner sc = new Scanner(System.in);

    static RouteBST routeBST = new RouteBST();
    static BookingAVL bookingAVL = new BookingAVL();
    static TravelGraph graph = new TravelGraph();

    static BTreeIndex bTreeIndex = new BTreeIndex();
    static BPlusTreeIndex bPlusTreeIndex = new BPlusTreeIndex();

    static int[] seatArray = {50, 60, 45, 70, 40};
    static SegmentTree segmentTree = new SegmentTree(seatArray);
    static FenwickTree fenwickTree = new FenwickTree(10);

    public static void main(String[] args) {
        addSampleData();

        int choice;

        do {
            System.out.println("\n========== TravelFlow Menu ==========");
            System.out.println("1. Add Route");
            System.out.println("2. Display Routes Sorted by RouteID");
            System.out.println("3. Search Route");
            System.out.println("4. Delete Route");
            System.out.println("5. Add Booking");
            System.out.println("6. Display Bookings Sorted by BookingID");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Display Booking Index");
            System.out.println("9. Price Range Search");
            System.out.println("10. Travel Connectivity");
            System.out.println("11. Cycle Detection");
            System.out.println("12. Shortest Route");
            System.out.println("13. Optimal Travel Network");
            System.out.println("14. Sort Routes by Duration");
            System.out.println("15. Sort Routes by Price");
            System.out.println("16. Sort Routes by Seats");
            System.out.println("17. Seat Range Query");
            System.out.println("18. Booking Statistics");
            System.out.println("19. Travel Optimization Demo");
            System.out.println("20. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addRoute();
                    break;

                case 2:
                    routeBST.displaySortedRoutes();
                    break;

                case 3:
                    searchRoute();
                    break;

                case 4:
                    deleteRoute();
                    break;

                case 5:
                    addBooking();
                    break;

                case 6:
                    bookingAVL.displayBookings();
                    break;

                case 7:
                    cancelBooking();
                    break;

                case 8:
                    bTreeIndex.display();
                    break;

                case 9:
                    priceRangeSearch();
                    break;

                case 10:
                    bfsConnectivity();
                    break;

                case 11:
                    if (graph.hasCycle())
                        System.out.println("Cycle found in transportation network.");
                    else
                        System.out.println("No cycle found.");
                    break;

                case 12:
                    dijkstraRoute();
                    break;

                case 13:
                    mst();
                    break;

                case 14:
                    sortByDuration();
                    break;

                case 15:
                    sortByPrice();
                    break;

                case 16:
                    sortBySeats();
                    break;

                case 17:
                    segmentTreeQuery();
                    break;

                case 18:
                    fenwickDemo();
                    break;

                case 19:
                    greedyDPDemo();
                    break;

                case 20:
                    System.out.println("Thank you for using TravelFlow.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 20);
    }

    static void addSampleData() {
        Route r1 = new Route(101, "Flight", "Hyderabad", "Delhi", 4500, 120, 50);
        Route r2 = new Route(102, "Train", "Delhi", "Mumbai", 1500, 900, 60);
        Route r3 = new Route(103, "Bus", "Mumbai", "Pune", 700, 180, 45);
        Route r4 = new Route(104, "Flight", "Pune", "Bangalore", 3500, 100, 70);
        Route r5 = new Route(105, "Train", "Bangalore", "Chennai", 1200, 360, 40);

        insertRouteToAll(r1);
        insertRouteToAll(r2);
        insertRouteToAll(r3);
        insertRouteToAll(r4);
        insertRouteToAll(r5);

        graph.addRoute("Hyderabad", "Delhi", 1200);
        graph.addRoute("Delhi", "Mumbai", 1400);
        graph.addRoute("Mumbai", "Pune", 150);
        graph.addRoute("Pune", "Bangalore", 850);
        graph.addRoute("Bangalore", "Chennai", 350);

        Booking b1 = new Booking(201, 101, "Ravi", 2);
        Booking b2 = new Booking(202, 102, "Anu", 1);

        bookingAVL.insert(b1);
        bookingAVL.insert(b2);

        bTreeIndex.insert(201);
        bTreeIndex.insert(202);

        fenwickTree.update(0, 2);
        fenwickTree.update(1, 1);
    }

    static void insertRouteToAll(Route route) {
        routeBST.insert(route);
        bPlusTreeIndex.insert(route);
    }

    static void addRoute() {
        System.out.print("Enter Route ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Type Flight/Train/Bus: ");
        String type = sc.nextLine();

        System.out.print("Enter Source City: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination City: ");
        String destination = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Duration in minutes: ");
        int duration = sc.nextInt();

        System.out.print("Enter Seats: ");
        int seats = sc.nextInt();

        Route route = new Route(id, type, source, destination, price, duration, seats);

        insertRouteToAll(route);
        graph.addRoute(source, destination, duration);

        System.out.println("Route added successfully.");
    }

    static void searchRoute() {
        System.out.print("Enter Route ID to search: ");
        int id = sc.nextInt();

        Route r = routeBST.search(id);

        if (r == null)
            System.out.println("Route not found.");
        else
            System.out.println(r);
    }

    static void deleteRoute() {
        System.out.print("Enter Route ID to delete: ");
        int id = sc.nextInt();

        Route r = routeBST.search(id);

        if (r == null) {
            System.out.println("Route not found.");
            return;
        }

        routeBST.delete(id);
        System.out.println("Route deleted successfully.");
    }

    static void addBooking() {
        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();

        System.out.print("Enter Route ID: ");
        int routeId = sc.nextInt();

        Route route = routeBST.search(routeId);

        if (route == null) {
            System.out.println("Route not found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Seats to Book: ");
        int seats = sc.nextInt();

        if (seats > route.seats) {
            System.out.println("Not enough seats available. Passenger added to waitlist.");
            return;
        }

        route.seats -= seats;

        Booking booking = new Booking(bookingId, routeId, name, seats);

        bookingAVL.insert(booking);
        bTreeIndex.insert(bookingId);
        fenwickTree.update(routeId % 10, seats);

        System.out.println("Booking confirmed.");
    }

    static void cancelBooking() {
        System.out.print("Enter Booking ID to cancel: ");
        int bookingId = sc.nextInt();

        Booking booking = bookingAVL.search(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        booking.status = "CANCELLED";
        bookingAVL.delete(bookingId);
        bTreeIndex.delete(bookingId);

        Route route = routeBST.search(booking.routeId);

        if (route != null)
            route.seats += booking.seatsBooked;

        System.out.println("Booking cancelled successfully.");
    }

    static void priceRangeSearch() {
        System.out.print("Enter minimum price: ");
        double low = sc.nextDouble();

        System.out.print("Enter maximum price: ");
        double high = sc.nextDouble();

        bPlusTreeIndex.rangeSearch(low, high);
    }

    static void bfsConnectivity() {
        sc.nextLine();

        System.out.print("Enter starting city: ");
        String city = sc.nextLine();

        graph.bfs(city);
    }

    static void dijkstraRoute() {
        sc.nextLine();

        System.out.print("Enter starting city: ");
        String city = sc.nextLine();

        graph.dijkstra(city);
    }

    static void mst() {
        sc.nextLine();

        System.out.print("Enter starting city: ");
        String city = sc.nextLine();

        graph.primMST(city);
    }

    static void sortByDuration() {
        ArrayList<Route> routes = routeBST.getSortedRoutes();

        SortUtils.mergeSortByDuration(routes);

        System.out.println("Routes sorted by duration:");
        for (Route r : routes)
            System.out.println(r);
    }

    static void sortByPrice() {
        ArrayList<Route> routes = routeBST.getSortedRoutes();

        SortUtils.quickSortByPrice(routes, 0, routes.size() - 1);

        System.out.println("Routes sorted by price:");
        for (Route r : routes)
            System.out.println(r);
    }

    static void sortBySeats() {
        ArrayList<Route> routes = routeBST.getSortedRoutes();

        SortUtils.heapSortBySeats(routes);

        System.out.println("Routes sorted by seats:");
        for (Route r : routes)
            System.out.println(r);
    }

    static void segmentTreeQuery() {
        System.out.println("Seat array index example:");
        System.out.println("0 1 2 3 4");
        System.out.println("50 60 45 70 40");

        System.out.print("Enter left index: ");
        int l = sc.nextInt();

        System.out.print("Enter right index: ");
        int r = sc.nextInt();

        System.out.println("Total available seats in range = " + segmentTree.query(l, r));
    }

    static void fenwickDemo() {
        System.out.println("This option stores cumulative booking statistics.");

        System.out.print("Enter route index from 0 to 9: ");
        int index = sc.nextInt();

        System.out.print("Enter bookings to add: ");
        int value = sc.nextInt();

        fenwickTree.update(index, value);

        System.out.println("Total bookings from index 0 to " + index + " = "
                + fenwickTree.prefixSum(index));
    }

    static void greedyDPDemo() {
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};

        GreedyDPUtils.activitySelection(start, finish);

        int[] weight = {10, 20, 30};
        int[] profit = {60, 100, 120};

        System.out.println("Maximum luggage/cargo profit: "
                + GreedyDPUtils.fractionalKnapsack(weight, profit, 50));

        System.out.println("Best travel package profit: "
                + GreedyDPUtils.zeroOneKnapsack(weight, profit, 50));

        sc.nextLine();

        System.out.print("Enter wrong search word: ");
        String wrong = sc.nextLine();

        System.out.print("Enter correct word: ");
        String correct = sc.nextLine();

        System.out.println("Minimum corrections needed = "
                + GreedyDPUtils.editDistance(wrong, correct));
    }
}