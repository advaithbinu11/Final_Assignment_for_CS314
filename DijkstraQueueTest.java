public class DijkstraQueueTest {
        // return a Graph based on the given edges
    private static Graph getGraph(String[][] edges, boolean directed) {
        Graph result = new Graph();
        for (String[] edge : edges) {
            result.addEdge(edge[0], edge[1], Double.parseDouble(edge[2]));
            // If edges are for an undirected graph add edge in other direction too.
            if (!directed) {
                result.addEdge(edge[1], edge[0], Double.parseDouble(edge[2]));
            }
        }
        return result;
    }
	public static void main(String[] args) {
        System.out.println("Graph #5 Tests:");

String[][] g5Edges = {
    {"S", "A", "100"},
    {"S", "B", "90"},
    {"S", "C", "80"},
    {"S", "D", "70"},
    {"S", "E", "60"},
    {"S", "F", "50"},

    {"F", "A", "1"},
    {"E", "A", "2"},
    {"D", "A", "3"},
    {"C", "A", "4"},
    {"B", "A", "5"},

    {"A", "G", "1"},
    {"G", "H", "1"},
    {"H", "I", "1"},
    {"I", "J", "1"},
    {"J", "K", "1"}
};

Graph g5 = getGraph(g5Edges, false);

g5.dijkstra("S");

System.out.println("Path to A: " + g5.getPath("A"));
System.out.println("Path to G: " + g5.getPath("G"));
System.out.println("Path to H: " + g5.getPath("H"));
System.out.println("Path to I: " + g5.getPath("I"));
System.out.println("Path to J: " + g5.getPath("J"));
System.out.println("Path to K: " + g5.getPath("K"));
}
}