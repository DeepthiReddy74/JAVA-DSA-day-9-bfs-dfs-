import java.util.*;
 class graph
{
    private Map<Integer,List<Integer>>adjacentlist=new HashMap<>();
    public void addnode(int value)
    {
        adjacentlist.putIfAbsent(value,new ArrayList<>());
    }
     // adding the edges to the graph
    public void addEdge(int u, int v) {
        adjacentlist.putIfAbsent(u, new ArrayList<>());
        adjacentlist.putIfAbsent(v, new ArrayList<>());

        if (!adjacentlist.get(u).contains(v))
            adjacentlist.get(u).add(v);

        if (!adjacentlist.get(v).contains(u))
            adjacentlist.get(v).add(u);
    }

    // printing the graph
    public void printGraph() {
        for (int node : adjacentlist.keySet()) {
            System.out.println(node + " -> " + adjacentlist.get(node));
        }
    }
}
public class graph_traversal
{
public static void main(String args[])
{
    graph a=new graph();
    a.addnode(1);
    a.addnode(2);
    a.addnode(3);
    a.addnode(4);
    a.addnode(5);
    a.addnode(6);
    a.addEdge(1, 2);
    a.addEdge(2, 4);
    a.addEdge(2, 3);
    a.addEdge(3, 6);
    a.addEdge(4, 2);
    a.addEdge(5, 1);
    a.addEdge(6, 3);
    a.printGraph();
}
}