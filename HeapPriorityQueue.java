import java.util.PriorityQueue;
import java.util.Scanner;

public class HeapPriorityQueue {
 static Scanner sc = new Scanner(System.in);
    public static void run(){


        PriorityQueue<Integer> pq =
                new PriorityQueue<>();

        while(true){

            System.out.println(
                    "\n--- Emergency Queue ---"
            );

            System.out.println(
                    "1.Add Emergency"
            );

            System.out.println(
                    "2.Process Emergency"
            );

            System.out.println(
                    "3.View Queue"
            );

            System.out.println(
                    "4.Back"
            );

            int ch =
                    sc.nextInt();

            switch(ch){

                case 1:

                    System.out.print(
                            "Priority: "
                    );

                    pq.add(
                            sc.nextInt()
                    );

                    System.out.println(
                            "Added"
                    );

                    break;

                case 2:

                    if(pq.isEmpty()){

                        System.out.println(
                                "No Emergencies"
                        );
                    }
                    else{

                        System.out.println(
                                "Processing Priority "
                                        +
                                        pq.poll()
                        );
                    }

                    break;

                case 3:

                    System.out.println(
                            "Current Queue:"
                    );

                    System.out.println(
                            pq
                    );

                    break;

                case 4:
                    return;        
            }
             
        }
    }
}