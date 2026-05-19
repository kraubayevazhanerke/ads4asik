import java.util.*;

public class ReconstructRoute
{
    static Map<String, PriorityQueue<String>> graph = new HashMap<>();

    static LinkedList<String> route = new LinkedList<>();

    static void dfs(String airport)
    {
        while (
                graph.containsKey(airport)
                        && !graph.get(airport).isEmpty()
        )
        {
            String next = graph.get(airport).poll();

            dfs(next);
        }

        route.addFirst(airport);
    }

    public static void main(String[] args)
    {
        String[][] tickets = {
                {"MUC", "LHR"},
                {"JFK", "MUC"},
                {"SFO", "SJC"},
                {"LHR", "SFO"}
        };

        for (String[] ticket : tickets)
        {
            graph.putIfAbsent(
                    ticket[0],
                    new PriorityQueue<>()
            );

            graph.get(ticket[0]).add(ticket[1]);
        }

        dfs("JFK");

        System.out.println(route);
    }
}