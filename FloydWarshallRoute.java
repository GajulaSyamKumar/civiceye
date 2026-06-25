import java.util.Scanner;

public class FloydWarshallRoute {
 static Scanner sc = new Scanner(System.in);
    public static void run() {

        

        System.out.print("Number Of Areas: ");
        int n = sc.nextInt();

        int[][] graph = new int[n][n];

        System.out.println("Enter Distance Matrix");
        System.out.println("(Enter 9999 for No Direct Route)");

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                graph[i][j] = sc.nextInt();
            }
        }

        for(int k=0;k<n;k++){

            for(int i=0;i<n;i++){

                for(int j=0;j<n;j++){

                    if(graph[i][k] + graph[k][j]
                            < graph[i][j]){

                        graph[i][j] =
                                graph[i][k]
                                        +
                                        graph[k][j];
                    }
                }
            }
        }

        System.out.println("\nShortest Route Matrix");

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                System.out.print(
                        graph[i][j] + " "
                );
            }

            System.out.println();
           
        }
    }
}