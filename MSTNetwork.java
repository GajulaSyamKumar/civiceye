import java.util.Scanner;

public class MSTNetwork {
 static Scanner sc = new Scanner(System.in);
    static int minKey(
            int[] key,
            boolean[] mstSet){

        int min =
                Integer.MAX_VALUE;

        int minIndex = -1;

        for(int v=0;v<key.length;v++){

            if(!mstSet[v]
                    &&
                    key[v] < min){

                min = key[v];
                minIndex = v;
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
                "Enter Cost Matrix:"
        );

        for(int i=0;i<V;i++){

            for(int j=0;j<V;j++){

                graph[i][j] =
                        sc.nextInt();
            }
        }

        int[] parent =
                new int[V];

        int[] key =
                new int[V];

        boolean[] mstSet =
                new boolean[V];

        for(int i=0;i<V;i++){

            key[i] =
                    Integer.MAX_VALUE;
        }

        key[0] = 0;
        parent[0] = -1;

        for(int count=0;
            count<V-1;
            count++){

            int u =
                    minKey(
                            key,
                            mstSet
                    );

            mstSet[u] = true;

            for(int v=0;
                v<V;
                v++){

                if(graph[u][v]!=0
                        &&
                        !mstSet[v]
                        &&
                        graph[u][v]
                                <
                                key[v]){

                    parent[v] = u;

                    key[v] =
                            graph[u][v];
                }
            }
        }

        int total = 0;

        System.out.println(
                "\nMinimum Network:"
        );

        for(int i=1;i<V;i++){

            System.out.println(
                    parent[i]
                            +
                            " - "
                            +
                            i
                            +
                            " = "
                            +
                            graph[i][parent[i]]
            );

            total +=
                    graph[i][parent[i]];
        }

        System.out.println(
                "Total Cost = "
                        + total
        );
        
    }
      
}