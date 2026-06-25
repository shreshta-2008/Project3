package travelflow;

import java.util.*;

public class TravelGraph {
    class Edge {
        String to;
        int weight;

        Edge(String to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    HashMap<String, ArrayList<Edge>> graph = new HashMap<>();

    public void addRoute(String source, String destination, int distance) {
        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(destination, new ArrayList<>());

        graph.get(source).add(new Edge(destination, distance));
        graph.get(destination).add(new Edge(source, distance));
    }

    public void bfs(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("City not found.");
            return;
        }

        HashSet<String> visited = new HashSet<>();
        Queue<String> q = new LinkedList<>();

        q.add(start);
        visited.add(start);

        System.out.print("BFS Connectivity: ");

        while (!q.isEmpty()) {
            String city = q.poll();
            System.out.print(city + " ");

            for (Edge e : graph.get(city)) {
                if (!visited.contains(e.to)) {
                    visited.add(e.to);
                    q.add(e.to);
                }
            }
        }

        System.out.println();
    }

    public boolean hasCycle() {
        HashSet<String> visited = new HashSet<>();

        for (String city : graph.keySet()) {
            if (!visited.contains(city)) {
                if (dfsCycle(city, null, visited))
                    return true;
            }
        }

        return false;
    }

    private boolean dfsCycle(String city, String parent, HashSet<String> visited) {
        visited.add(city);

        for (Edge e : graph.get(city)) {
            if (!visited.contains(e.to)) {
                if (dfsCycle(e.to, city, visited))
                    return true;
            } else if (!e.to.equals(parent)) {
                return true;
            }
        }

        return false;
    }

    public void dijkstra(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("City not found.");
            return;
        }

        HashMap<String, Integer> dist = new HashMap<>();

        for (String city : graph.keySet())
            dist.put(city, Integer.MAX_VALUE);

        dist.put(start, 0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(start);

        while (!pq.isEmpty()) {
            String city = pq.poll();

            for (Edge e : graph.get(city)) {
                int newDist = dist.get(city) + e.weight;

                if (newDist < dist.get(e.to)) {
                    dist.put(e.to, newDist);
                    pq.add(e.to);
                }
            }
        }

        System.out.println("Shortest distances from " + start + ":");
        for (String city : dist.keySet())
            System.out.println(city + " = " + dist.get(city));
    }

    public void primMST(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("City not found.");
            return;
        }

        HashSet<String> visited = new HashSet<>();

        PriorityQueue<String[]> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> Integer.parseInt(a[2]))
        );

        visited.add(start);

        for (Edge e : graph.get(start))
            pq.add(new String[]{start, e.to, String.valueOf(e.weight)});

        int total = 0;

        System.out.println("Minimum Spanning Tree:");

        while (!pq.isEmpty()) {
            String[] edge = pq.poll();
            String from = edge[0];
            String to = edge[1];
            int weight = Integer.parseInt(edge[2]);

            if (visited.contains(to))
                continue;

            visited.add(to);
            total += weight;

            System.out.println(from + " - " + to + " : " + weight);

            for (Edge e : graph.get(to)) {
                if (!visited.contains(e.to))
                    pq.add(new String[]{to, e.to, String.valueOf(e.weight)});
            }
        }

        System.out.println("Total MST Cost: " + total);
    }
}