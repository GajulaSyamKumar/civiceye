import java.util.Scanner;

public class FenwickStatistics {
    static Scanner sc = new Scanner(System.in);
    static int[] BIT;
    static int n;

    static void update(
            int index,
            int value){

        while(index<=n){

            BIT[index]+=value;

            index+=index&(-index);
        }
    }

    static int query(int index){

        int sum=0;

        while(index>0){

            sum+=BIT[index];

            index-=index&(-index);
        }

        return sum;
    }

    public static void run(){

       
        System.out.print(
                "Number Of Days: "
        );

        n=sc.nextInt();

        BIT=new int[n+1];

        for(int i=1;i<=n;i++){

            System.out.print(
                    "Revenue Day "
                            +i+
                            ": "
            );

            int value=sc.nextInt();

            update(i,value);
        }

        while(true){

            System.out.println(
                    "\n--- Revenue Statistics ---"
            );

            System.out.println(
                    "1.Prefix Revenue"
            );

            System.out.println(
                    "2.Back"
            );

            int ch=sc.nextInt();

            switch(ch){

                case 1:

                    System.out.print(
                            "Enter Day: "
                    );

                    int day=sc.nextInt();

                    System.out.println(
                            "Revenue Till Day "
                                    +day+
                                    " = "
                                    +query(day)
                    );

                    break;

                case 2:
                    return;
            }
        }
    }
}