import java.util.*;

public class GraphAssignment
{
    static ArrayList<Integer>[] graph = new ArrayList[7];
    static boolean[] visited = new boolean[7];

    static void dfs(int node)
    {
        visited[node] = true;

        System.out.print((char)(node + 'A') + " ");

        for (int next : graph[node])
        {
            if (!visited[next])
            {
                dfs(next);
            }
        }
    }

    static void bfs(int start)
    {
        boolean[] used = new boolean[7];

        Queue<Integer> queue = new LinkedList<>();

        used[start] = true;

        queue.add(start);

        while (!queue.isEmpty())
        {
            int node = queue.poll();

            System.out.print((char)(node + 'A') + " ");

            for (int next : graph[node])
            {
                if (!used[next])
                {
                    used[next] = true;
                    queue.add(next);
                }
            }
        }
    }

    public static void main(String[] args)
    {
        for (int i = 0; i < 7; i++)
        {
            graph[i] = new ArrayList<>();
        }

        graph[0].addAll(Arrays.asList(2,1,3));
        graph[1].addAll(Arrays.asList(0,2,4,6));
        graph[2].addAll(Arrays.asList(0,1,3));
        graph[3].addAll(Arrays.asList(2,0));
        graph[4].addAll(Arrays.asList(6,5,1));
        graph[5].addAll(Arrays.asList(6,4));
        graph[6].addAll(Arrays.asList(5,1));

        System.out.print("DFS: ");
        dfs(0);

        System.out.println();

        System.out.print("BFS: ");
        bfs(0);
    }
}