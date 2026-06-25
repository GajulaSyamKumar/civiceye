import java.util.*;

public class GraphBFSDFS {

    static int vertices;
    static int[][] graph;
    static Scanner sc = new Scanner(System.in);

    static void bfs(int start){

        boolean[] visited = new boolean[vertices];

        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS Traversal: ");

        while(!q.isEmpty()){

            int node = q.poll();

            System.out.print(node + " ");

            for(int i=0;i<vertices;i++){

                if(graph[node][i] == 1 &&
                        !visited[i]){

                    visited[i] = true;
                    q.add(i);
                }
            }
        }

        System.out.println();
    }

    static void dfs(int node,
                    boolean[] visited){

        visited[node] = true;

        System.out.print(node + " ");

        for(int i=0;i<vertices;i++){

            if(graph[node][i] == 1 &&
                    !visited[i]){

                dfs(i,visited);
            }
        }
    }

    public static void run(){

        System.out.print(
                "Number Of Areas: "
        );

        vertices = sc.nextInt();

        graph =
                new int[vertices][vertices];

        System.out.print(
                "Number Of Roads: "
        );

        int edges = sc.nextInt();

        for(int i=0;i<edges;i++){

            System.out.print(
                    "Source Area: "
            );

            int u = sc.nextInt();

            System.out.print(
                    "Destination Area: "
            );

            int v = sc.nextInt();

            graph[u][v] = 1;
            graph[v][u] = 1;
        }

        while(true){

            System.out.println(
                    "\n--- Area Inspection ---"
            );

            System.out.println(
                    "1.BFS Inspection"
            );

            System.out.println(
                    "2.DFS Inspection"
            );

            System.out.println(
                    "3.Back"
            );

            int ch = sc.nextInt();

            switch(ch){

                case 1:

                    System.out.print(
                            "Start Area: "
                    );

                    bfs(sc.nextInt());

                    break;

                case 2:

                    System.out.print(
                            "Start Area: "
                    );

                    int start =
                            sc.nextInt();

                    System.out.print(
                            "DFS Traversal: "
                    );

                    dfs(
                            start,
                            new boolean[vertices]
                    );

                    System.out.println();

                    break;

                case 3:
                    return;
            }
        }
    }
}