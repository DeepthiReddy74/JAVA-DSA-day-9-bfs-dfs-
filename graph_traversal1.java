import java.util.*;
 class graph
{
    private Map<Integer,List<Integer>>adjacentlist=new HashMap<>();
    public void addnode(int value)
    {
        adjacentlist.putIfAbsent(value,new ArrayList<>());
    }
    public void edges(int v,int u)
    {
         adjacentlist.get(v).add(u);
        adjacentlist.get(u).add(v);
    }
    // printing the graph
    public void printGraph() {
        for (int node : adjacentlist.keySet()) {
            System.out.println(node + " -> " + adjacentlist.get(node));
        }
    }
    public void Bfs(int value)
    {
        Queue<Integer> queue=new LinkedList<>();
        Set<Integer>visited=new HashSet<>();
        queue.add(value);
        visited.add(value);
        System.out.println("BFS:");
        while (!queue.isEmpty())
        {
            int current=queue.poll();
            System.out.println(current+" ");
            for(int neighbour:adjacentlist.get(current))
            {
              if(!visited.contains(neighbour))
              {
                visited.add(neighbour);
                queue.add(neighbour);              
              } 
            }    
        }
        System.out.println();
    }
    public void Dfs(int start)
    {
        Set<Integer>visited=new HashSet<>();
        dfshelper(start,visited);
    }
    private void dfshelper(int node,Set<Integer>visited)
    {
        visited.add(node);
        System.out.print(node+" ");
        for(int neighbour:adjacentlist.get(node))
        {
            if(!visited.contains(neighbour))
            {
                dfshelper(neighbour, visited);
            }
        }
    }
}
public class graph_traversal1 {
    public static void main(String[] args) {
graph g = new graph();
        g.addnode(1);
        g.addnode(2);
        g.addnode(3);
        g.addnode(4);
        g.edges(1, 2);
        g.edges(1, 3);
        g.edges(2, 4);
        g.edges(3, 4);
        g.printGraph();
        // Calling BFS
        g.Bfs(1);
        g.Bfs(4);
        g.Bfs(3);
        //calling DFS 
        System.out.println("DFS:");
        g.Dfs(2);
        System.out.println();
        System.out.println("===================");
        g.Dfs(3);
        System.out.println();
        System.out.println("===================");
        g.Dfs(1);
        System.out.println();
        System.out.println("===================");
        g.Dfs(4);
    }
}
