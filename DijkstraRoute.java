import java.util.Scanner;

public class DijkstraRoute {
 static Scanner sc = new Scanner(System.in);
    static int minDistance(
            int[] dist,
            boolean[] visited,
            int V){

        int min =
                Integer.MAX_VALUE;

        int minIndex = -1;

        for(int i=0;i<V;i++){

            if(!visited[i]
                    &&
                    dist[i] < min){

                min = dist[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    public static void run(){

      
        System.out.print(
                "Number Of Areas: "
        );

        int V = sc.nextInt();

        int[][] graph =
                new int[V][V];

        System.out.println(
                "Enter Distance Matrix:"
        );

        for(int i=0;i<V;i++){

            for(int j=0;j<V;j++){

                graph[i][j] =
                        sc.nextInt();
            }
        }

        System.out.print(
                "Enter Source Area: "
        );

        int source =
                sc.nextInt();

        int[] dist =
                new int[V];

        boolean[] visited =
                new boolean[V];

        for(int i=0;i<V;i++){

            dist[i] =
                    Integer.MAX_VALUE;
        }

        dist[source] = 0;

        for(int count=0;
            count<V-1;
            count++){

            int u =
                    minDistance(
                            dist,
                            visited,
                            V
                    );

            visited[u] = true;

            for(int v=0;
                v<V;
                v++){

                if(!visited[v]
                        &&
                        graph[u][v]!=0
                        &&
                        dist[u]
                                !=
                                Integer.MAX_VALUE
                        &&
                        dist[u]
                                +
                                graph[u][v]
                                <
                                dist[v]){

                    dist[v]
                            =
                            dist[u]
                                    +
                                    graph[u][v];
                }
            }
        }

        System.out.println(
                "\nEmergency Routes"
        );

        for(int i=0;i<V;i++){

            System.out.println(
                    source
                            +
                            " -> "
                            +
                            i
                            +
                            " = "
                            +
                            dist[i]
            );
             
        }
    }
}