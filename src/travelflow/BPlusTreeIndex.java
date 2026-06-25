package travelflow;

import java.util.*;

public class BPlusTreeIndex {
    TreeMap<Double, ArrayList<Route>> priceIndex = new TreeMap<>();

    public void insert(Route route) {
        priceIndex.putIfAbsent(route.price, new ArrayList<>());
        priceIndex.get(route.price).add(route);
    }

    public void rangeSearch(double low, double high) {
        SortedMap<Double, ArrayList<Route>> range = priceIndex.subMap(low, true, high, true);

        if (range.isEmpty()) {
            System.out.println("No routes found in this price range.");
            return;
        }

        System.out.println("Routes between price " + low + " and " + high + ":");

        for (double price : range.keySet()) {
            for (Route r : range.get(price))
                System.out.println(r);
        }
    }
}