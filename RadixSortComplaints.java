import java.util.Scanner;

public class RadixSortComplaints {
 static Scanner sc = new Scanner(System.in);
    static int getMax(int[] arr){

        int max = arr[0];

        for(int x : arr){

            if(x > max)
                max = x;
        }

        return max;
    }

    static void countSort(
            int[] arr,
            int exp){

        int n =
                arr.length;

        int[] output =
                new int[n];

        int[] count =
                new int[10];

        for(int i=0;i<n;i++)
            count[(arr[i]/exp)%10]++;

        for(int i=1;i<10;i++)
            count[i]+=count[i-1];

        for(int i=n-1;i>=0;i--){

            output[
                    count[
                            (arr[i]/exp)%10
                            ]-1
                    ]
                    =
                    arr[i];

            count[
                    (arr[i]/exp)%10
                    ]--;
        }

        for(int i=0;i<n;i++)
            arr[i]=output[i];
    }

    static void radixSort(
            int[] arr){

        int max =
                getMax(arr);

        for(int exp=1;
            max/exp>0;
            exp*=10){

            countSort(
                    arr,
                    exp
            );
        }
    }

    public static void run(){

        

        System.out.print(
                "Number Of Complaints: "
        );

        int n =
                sc.nextInt();

        int[] ids =
                new int[n];

        for(int i=0;i<n;i++){

            System.out.print(
                    "Complaint ID: "
            );

            ids[i] =
                    sc.nextInt();
        }

        radixSort(ids);

        System.out.println(
                "\nSorted Complaint IDs"
        );

        for(int x : ids)
            System.out.print(
                    x + " "
            );

        System.out.println();
         
    }
}