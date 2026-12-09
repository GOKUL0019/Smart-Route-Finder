
import java.util.*;

public class Main {

    public static void dijkstra(int source, int destination,
                                ArrayList<ArrayList<int[]>> graph,
                                String[] cities) {

        int n = graph.size();

        int[] dist = new int[n];
        int[] parent = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        // Min Heap: {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[source] = 0;
        pq.add(new int[]{0, source});

        while (!pq.isEmpty()) {

            int[] top = pq.poll();

            int currDist = top[0];
            int node = top[1];

            if (currDist > dist[node])
                continue;

            for (int[] edge : graph.get(node)) {

                int neighbour = edge[0];
                int weight = edge[1];

                if (dist[node] + weight < dist[neighbour]) {

                    dist[neighbour] = dist[node] + weight;
                    parent[neighbour] = node;

                    pq.add(new int[]{dist[neighbour], neighbour});
                }
            }
        }

        if (dist[destination] == Integer.MAX_VALUE) {
            System.out.println("\nNo route exists.");
            return;
        }

        System.out.println("\nShortest Distance: "
                           + dist[destination] + " km");

        ArrayList<Integer> path = new ArrayList<>();

        int curr = destination;

        while (curr != -1) {
            path.add(curr);
            curr = parent[curr];
        }

        Collections.reverse(path);

        System.out.println("Route:");

        for (int i = 0; i < path.size(); i++) {

            System.out.print(cities[path.get(i)]);

            if (i != path.size() - 1)
                System.out.print(" -> ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();

        String[] cities = new String[n];

        System.out.println("Enter city names:");

        for (int i = 0; i < n; i++) {
            cities[i] = sc.next();
        }

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.print("Enter number of roads: ");
        int roads = sc.nextInt();

        System.out.println("\nEnter roads:");
        System.out.println("Format: city1_index city2_index distance\n");

        for (int i = 0; i < roads; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph.get(u).add(new int[]{v, w});
            graph.get(v).add(new int[]{u, w});
        }

        System.out.println("\nCity List:");

        for (int i = 0; i < n; i++) {
            System.out.println(i + " -> " + cities[i]);
        }

        System.out.print("\nEnter source city index: ");
        int source = sc.nextInt();

        System.out.print("Enter destination city index: ");
        int destination = sc.nextInt();

        dijkstra(source, destination, graph, cities);

        sc.close();
    }
}
