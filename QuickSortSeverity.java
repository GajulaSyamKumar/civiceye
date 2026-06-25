import java.util.Scanner;

public class QuickSortSeverity {
 static Scanner sc = new Scanner(System.in);
    static int partition(
            int[] arr,
            int low,
            int high){

        int pivot = arr[high];

        int i = low - 1;

        for(int j=low;j<high;j++){

            if(arr[j] < pivot){

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;
    }

    static void quickSort(
            int[] arr,
            int low,
            int high){

        if(low < high){

            int pi =
                    partition(
                            arr,
                            low,
                            high
                    );

            quickSort(
                    arr,
                    low,
                    pi-1
            );

            quickSort(
                    arr,
                    pi+1,
                    high
            );
        }
    }

    public static void run(){

       

        System.out.print(
                "Number Of Incidents: "
        );

        int n =
                sc.nextInt();

        int[] severity =
                new int[n];

        for(int i=0;i<n;i++){

            System.out.print(
                    "Severity (1-10): "
            );

            severity[i] =
                    sc.nextInt();
        }

        quickSort(
                severity,
                0,
                n-1
        );

        System.out.println(
                "\nSeverity Ranking"
        );

        for(int x : severity)
            System.out.print(
                    x + " "
            );

        System.out.println();
        
    }
}