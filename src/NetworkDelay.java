import java.util.*;

public class NetworkDelay
{
    static class Pair
    {
        int node;
        int time;

        Pair(int node, int time)
        {
            this.node = node;
            this.time = time;
        }
    }

    public static int networkDelayTime(int[][] times, int n, int k)
    {
        ArrayList<Pair>[] graph = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++)
        {
            graph[i] = new ArrayList<>();
        }

        for (int[] t : times)
        {
            graph[t[0]].add(new Pair(t[1], t[2]));
        }

        int[] dist = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        PriorityQueue<Pair> pq =
                new PriorityQueue<>((a, b) -> a.time - b.time);

        pq.add(new Pair(k, 0));

        while (!pq.isEmpty())
        {
            Pair current = pq.poll();

            for (Pair next : graph[current.node])
            {
                int newTime = current.time + next.time;

                if (newTime < dist[next.node])
                {
                    dist[next.node] = newTime;

                    pq.add(new Pair(next.node, newTime));
                }
            }
        }

        int answer = 0;

        for (int i = 1; i <= n; i++)
        {
            if (dist[i] == Integer.MAX_VALUE)
            {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }

    public static void main(String[] args)
    {
        int[][] times = {
                {2,1,1},
                {2,3,1},
                {3,4,1}
        };

        System.out.println(networkDelayTime(times, 4, 2));
    }
}