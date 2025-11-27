import java.util.*;

public class DijkstrasRouting
{
    static final int V = 5;
    static final int INF = Integer.MAX_VALUE;
    static String[] names = {"A", "B", "C", "D", "E"};

    int minDist(int[] dist, boolean[] used)
    {
        int min = INF, idx = -1;
        for (int i = 0; i < V; i++)
        {
            if (!used[i] && dist[i] <= min)
            {
                min = dist[i];
                idx = i;
            }
        }
        return idx;
    }

    void dijkstra(int[][] graph, int src)
    {
        int[] dist = new int[V];
        boolean[] used = new boolean[V];
        String[] path = new String[V];

        Arrays.fill(dist, INF);
        Arrays.fill(used, false);
        for (int i = 0; i < V; i++)
        {
            path[i] = names[src];
        }

        dist[src] = 0;

        for (int step = 0; step < V - 1; step++)
        {
            int u = minDist(dist, used);
            used[u] = true;

            System.out.println("Step " + (step + 1) + ":");
            System.out.println("Visited: " + Arrays.toString(used));
            System.out.println("Distance: " + Arrays.toString(dist));

            for (int v = 0; v < V; v++)
            {
                if (!used[v] && graph[u][v] != 0 && dist[u] != INF &&
                    dist[u] + graph[u][v] < dist[v])
                {
                    dist[v] = dist[u] + graph[u][v];
                    path[v] = path[u] + " -> " + names[v];
                }
            }

            System.out.println("Updated Distance: " + Arrays.toString(dist));
            System.out.println("Updated Path: " + Arrays.toString(path) + "\n");
        }

        System.out.println("\nVertex\tDistance\tPath");
        for (int i = 0; i < V; i++)
        {
            if (i != src)
            {
                System.out.println(names[src] + " -> " + names[i] + "\t" +
                        dist[i] + "\t\t" + path[i]);
            }
        }
    }

    public static void main(String[] args)
    {
        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };
        DijkstrasRouting obj = new DijkstrasRouting();
        obj.dijkstra(graph, 0);
    }
}