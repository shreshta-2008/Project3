package travelflow;

import java.util.*;

public class BookingAVL {
    class Node {
        Booking booking;
        Node left, right;
        int height;

        Node(Booking booking) {
            this.booking = booking;
            height = 1;
        }
    }

    Node root;

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private int balance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node t = x.right;

        x.right = y;
        y.left = t;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node t = y.left;

        y.left = x;
        x.right = t;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public void insert(Booking booking) {
        root = insertRec(root, booking);
    }

    private Node insertRec(Node node, Booking booking) {
        if (node == null) return new Node(booking);

        if (booking.bookingId < node.booking.bookingId)
            node.left = insertRec(node.left, booking);
        else if (booking.bookingId > node.booking.bookingId)
            node.right = insertRec(node.right, booking);
        else
            return node;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int b = balance(node);

        if (b > 1 && booking.bookingId < node.left.booking.bookingId)
            return rightRotate(node);

        if (b < -1 && booking.bookingId > node.right.booking.bookingId)
            return leftRotate(node);

        if (b > 1 && booking.bookingId > node.left.booking.bookingId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (b < -1 && booking.bookingId < node.right.booking.bookingId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public Booking search(int bookingId) {
        Node temp = root;

        while (temp != null) {
            if (bookingId == temp.booking.bookingId)
                return temp.booking;
            else if (bookingId < temp.booking.bookingId)
                temp = temp.left;
            else
                temp = temp.right;
        }

        return null;
    }

    public void delete(int bookingId) {
        root = deleteRec(root, bookingId);
    }

    private Node deleteRec(Node root, int bookingId) {
        if (root == null) return null;

        if (bookingId < root.booking.bookingId)
            root.left = deleteRec(root.left, bookingId);
        else if (bookingId > root.booking.bookingId)
            root.right = deleteRec(root.right, bookingId);
        else {
            if (root.left == null || root.right == null) {
                Node temp = root.left != null ? root.left : root.right;

                if (temp == null)
                    return null;
                else
                    root = temp;
            } else {
                Node temp = minValueNode(root.right);
                root.booking = temp.booking;
                root.right = deleteRec(root.right, temp.booking.bookingId);
            }
        }

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int b = balance(root);

        if (b > 1 && balance(root.left) >= 0)
            return rightRotate(root);

        if (b > 1 && balance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (b < -1 && balance(root.right) <= 0)
            return leftRotate(root);

        if (b < -1 && balance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private Node minValueNode(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    public void displayBookings() {
        ArrayList<Booking> list = new ArrayList<>();
        inorder(root, list);

        if (list.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking b : list)
            System.out.println(b);
    }

    private void inorder(Node root, ArrayList<Booking> list) {
        if (root != null) {
            inorder(root.left, list);
            list.add(root.booking);
            inorder(root.right, list);
        }
    }
}