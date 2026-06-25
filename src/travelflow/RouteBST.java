package travelflow;

import java.util.*;

public class RouteBST {
    class Node {
        Route route;
        Node left, right;

        Node(Route route) {
            this.route = route;
        }
    }

    Node root;

    public void insert(Route route) {
        root = insertRec(root, route);
    }

    private Node insertRec(Node root, Route route) {
        if (root == null) return new Node(route);

        if (route.routeId < root.route.routeId)
            root.left = insertRec(root.left, route);
        else if (route.routeId > root.route.routeId)
            root.right = insertRec(root.right, route);
        else
            root.route = route;

        return root;
    }

    public Route search(int routeId) {
        Node temp = root;

        while (temp != null) {
            if (routeId == temp.route.routeId)
                return temp.route;
            else if (routeId < temp.route.routeId)
                temp = temp.left;
            else
                temp = temp.right;
        }

        return null;
    }

    public void delete(int routeId) {
        root = deleteRec(root, routeId);
    }

    private Node deleteRec(Node root, int routeId) {
        if (root == null) return null;

        if (routeId < root.route.routeId)
            root.left = deleteRec(root.left, routeId);
        else if (routeId > root.route.routeId)
            root.right = deleteRec(root.right, routeId);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node minNode = findMin(root.right);
            root.route = minNode.route;
            root.right = deleteRec(root.right, minNode.route.routeId);
        }

        return root;
    }

    private Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    public ArrayList<Route> getSortedRoutes() {
        ArrayList<Route> list = new ArrayList<>();
        inorder(root, list);
        return list;
    }

    private void inorder(Node root, ArrayList<Route> list) {
        if (root != null) {
            inorder(root.left, list);
            list.add(root.route);
            inorder(root.right, list);
        }
    }

    public void displaySortedRoutes() {
        ArrayList<Route> list = getSortedRoutes();

        if (list.isEmpty()) {
            System.out.println("No routes available.");
            return;
        }

        for (Route r : list)
            System.out.println(r);
    }
}