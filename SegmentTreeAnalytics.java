import java.util.Scanner;

public class SegmentTreeAnalytics {

    static int[] arr;
    static int[] tree;
    static int n;
     static Scanner sc = new Scanner(System.in);
    static void build(int node,int start,int end){

        if(start==end){

            tree[node]=arr[start];
        }
        else{

            int mid=(start+end)/2;

            build(2*node,start,mid);
            build(2*node+1,mid+1,end);

            tree[node]=
                    tree[2*node]
                            +
                            tree[2*node+1];
        }
    }

    static int query(
            int node,
            int start,
            int end,
            int l,
            int r){

        if(r<start || end<l)
            return 0;

        if(l<=start && end<=r)
            return tree[node];

        int mid=(start+end)/2;

        return query(
                2*node,
                start,
                mid,
                l,
                r)
                +
                query(
                        2*node+1,
                        mid+1,
                        end,
                        l,
                        r);
    }

    public static void run(){

       
        System.out.print(
                "Enter Number Of Days: "
        );

        n=sc.nextInt();

        arr=new int[n];
        tree=new int[4*n];

        for(int i=0;i<n;i++){

            System.out.print(
                    "Complaints Day "
                            +(i+1)+": "
            );

            arr[i]=sc.nextInt();
        }

        build(1,0,n-1);

        while(true){

            System.out.println(
                    "\n--- Analytics Dashboard ---"
            );

            System.out.println(
                    "1.Range Complaint Count"
            );

            System.out.println(
                    "2.Back"
            );

            int ch=sc.nextInt();

            switch(ch){

                case 1:

                    System.out.print(
                            "Start Day Index: "
                    );

                    int l=sc.nextInt();

                    System.out.print(
                            "End Day Index: "
                    );

                    int r=sc.nextInt();

                    System.out.println(
                            "Total Complaints = "
                                    +
                                    query(
                                            1,
                                            0,
                                            n-1,
                                            l,
                                            r
                                    )
                    );

                    break;

                case 2:
                    return;
            }
            
        }
        
    }
    
}