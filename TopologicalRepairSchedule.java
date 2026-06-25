import java.util.*;

public class TopologicalRepairSchedule {
 static Scanner sc = new Scanner(System.in);
    public static void run() {

       

        System.out.print(
                "Number Of Tasks: "
        );

        int n = sc.nextInt();

        int[][] graph =
                new int[n][n];

        int[] indegree =
                new int[n];

        System.out.print(
                "Number Of Dependencies: "
        );

        int edges = sc.nextInt();

        for(int i=0;i<edges;i++){

            System.out.print(
                    "Task Before: "
            );

            int u = sc.nextInt();

            System.out.print(
                    "Task After: "
            );

            int v = sc.nextInt();

            graph[u][v] = 1;
            indegree[v]++;
        }

        Queue<Integer> q =
                new LinkedList<>();

        for(int i=0;i<n;i++){

            if(indegree[i]==0)
                q.add(i);
        }

        System.out.print(
                "Repair Order: "
        );

        while(!q.isEmpty()){

            int node = q.poll();

            System.out.print(
                    node + " "
            );

            for(int i=0;i<n;i++){

                if(graph[node][i]==1){

                    indegree[i]--;

                    if(indegree[i]==0)
                        q.add(i);
                }
            }
        }

        System.out.println();
    }
}