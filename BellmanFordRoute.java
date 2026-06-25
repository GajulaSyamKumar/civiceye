import java.util.Scanner;

public class BellmanFordRoute {
 static Scanner sc = new Scanner(System.in);
    static class Edge {

        int src;
        int dest;
        int weight;

        Edge(
                int src,
                int dest,
                int weight){

            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static void run(){

      
        System.out.print( "Number Of Areas: "
        );

        int V = sc.nextInt();

        System.out.print("Number Of Roads: ");
        int E =sc.nextInt();

        Edge[] edges =
                new Edge[E];

        for(int i=0;i<E;i++){

            System.out.println( "\nRoad "+(i+1)
            );

            System.out.print("Source: ");

            int src = sc.nextInt();

            System.out.print( "Destination: "
            );

            int dest = sc.nextInt();
            
System.out.print(  "Distance: ");

            int weight = sc.nextInt();

            edges[i] = new Edge(src,dest,weight);
        }

        System.out.print("Source Area: "); 

        int source =
                sc.nextInt();

        int[] dist =
                new int[V];

        for(int i=0;i<V;i++){

            dist[i] =
                    Integer.MAX_VALUE;
        }

        dist[source] = 0;

        for(int i=1;i<V;i++){

            for(Edge e : edges){

                if(dist[e.src]
                        !=
                        Integer.MAX_VALUE
                        &&
                        dist[e.src]
                                +
                                e.weight
                                <
                                dist[e.dest]){

                    dist[e.dest]
                            =
                            dist[e.src]
                                    +
                                    e.weight;
                }
            }
        }

        boolean negativeCycle =
                false;

        for(Edge e : edges){

            if(dist[e.src]
                    !=
                    Integer.MAX_VALUE
                    &&
                    dist[e.src]
                            +
                            e.weight
                            <
                            dist[e.dest]){

                negativeCycle = true;
            }
        }

        if(negativeCycle){

            System.out.println(
                    "Negative Cycle Found"
            );

            
        }

        System.out.println(
                "\nTraffic Route Costs"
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