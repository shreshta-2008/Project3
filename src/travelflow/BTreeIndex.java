package travelflow;

import java.util.*;

public class BTreeIndex {
    TreeSet<Integer> bookingIds = new TreeSet<>();

    public void insert(int bookingId) {
        bookingIds.add(bookingId);
    }

    public boolean search(int bookingId) {
        return bookingIds.contains(bookingId);
    }

    public void delete(int bookingId) {
        bookingIds.remove(bookingId);
    }

    public void display() {
        if (bookingIds.isEmpty()) {
            System.out.println("B-Tree Index is empty.");
            return;
        }

        System.out.println("B-Tree Booking Index:");
        for (int id : bookingIds)
            System.out.print(id + " ");

        System.out.println();
    }
}