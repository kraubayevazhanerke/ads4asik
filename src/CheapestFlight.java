import java.util.*;

public class CheapestFlight
{
    static class Node
    {
        int city;
        int cost;
        int stops;

        Node(int city, int cost, int stops)
        {
            this.city = city;
            this.cost = cost;
            this.stops = stops;
        }
    }

    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k)
    {
        ArrayList<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++)
        {
            graph[i] = new ArrayList<>();
        }

        for (int[] flight : flights)
        {
            graph[flight[0]].add(new int[]{flight[1], flight[2]});
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.cost - b.cost);

        pq.add(new Node(src, 0, 0));

        while (!pq.isEmpty())
        {
            Node current = pq.poll();

            if (current.city == dst)
            {
                return current.cost;
            }

            if (current.stops <= k)
            {
                for (int[] next : graph[current.city])
                {
                    pq.add(new Node(
                            next[0],
                            current.cost + next[1],
                            current.stops + 1
                    ));
                }
            }
        }

        return -1;
    }

    public static void main(String[] args)
    {
        int[][] flights = {
                {0,1,100},
                {1,2,100},
                {0,2,500}
        };

        System.out.println(findCheapestPrice(3, flights, 0, 2, 1));
    }
}