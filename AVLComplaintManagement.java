import java.util.Scanner;
import java.sql.*;

public class AVLComplaintManagement {

    static class Node {

        int id;
        String name;
        String complaint;
        String status;

        int height;

        Node left,right;

        Node(int id,String name,
             String complaint,
             String status){

            this.id=id;
            this.name=name;
            this.complaint=complaint;
            this.status=status;

            height=1;
        }
    }

    static Node root=null;

    static Scanner sc=new Scanner(System.in);

    static void loadFromDatabase() {
        root = null;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, complaint, status FROM complaints ORDER BY id")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String complaint = rs.getString("complaint");
                String status = rs.getString("status");
                root = insert(root, id, name, complaint, status);
            }
        } catch (SQLException e) {
            System.err.println("Error loading complaints from database: " + e.getMessage());
        }
    }

    static boolean saveToDatabase(int id, String name, String complaint, String status) {
        String sql = "INSERT INTO complaints (id, name, complaint, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, complaint);
            pstmt.setString(4, status);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Database error adding complaint: " + e.getMessage());
            return false;
        }
    }

    static int height(Node n){

        if(n==null)
            return 0;

        return n.height;
    }

    static int max(int a,int b){
        return Math.max(a,b);
    }

    static Node rightRotate(Node y){

        Node x=y.left;
        Node t2=x.right;

        x.right=y;
        y.left=t2;

        y.height=max(
                height(y.left),
                height(y.right)
        )+1;

        x.height=max(
                height(x.left),
                height(x.right)
        )+1;

        return x;
    }

    static Node leftRotate(Node x){

        Node y=x.right;
        Node t2=y.left;

        y.left=x;
        x.right=t2;

        x.height=max(
                height(x.left),
                height(x.right)
        )+1;

        y.height=max(
                height(y.left),
                height(y.right)
        )+1;

        return y;
    }

    static int balance(Node n){

        if(n==null)
            return 0;

        return height(n.left)
                - height(n.right);
    }

    static Node insert(Node node,
                       int id,
                       String name,
                       String complaint,
                       String status){

        if(node==null)
            return new Node(
                    id,name,
                    complaint,status
            );

        if(id<node.id)
            node.left=insert(
                    node.left,
                    id,name,
                    complaint,status
            );

        else if(id>node.id)
            node.right=insert(
                    node.right,
                    id,name,
                    complaint,status
            );

        else
            return node;

        node.height=
                1+
                max(
                        height(node.left),
                        height(node.right)
                );

        int bal=balance(node);

        if(bal>1 && id<node.left.id)
            return rightRotate(node);

        if(bal<-1 && id>node.right.id)
            return leftRotate(node);

        if(bal>1 && id>node.left.id){

            node.left=
                    leftRotate(node.left);

            return rightRotate(node);
        }

        if(bal<-1 && id<node.right.id){

            node.right=
                    rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    static Node search(Node root,int id){

        if(root==null || root.id==id)
            return root;

        if(id<root.id)
            return search(root.left,id);

        return search(root.right,id);
    }

    static void inorder(Node root){

        if(root!=null){

            inorder(root.left);

            System.out.println(
                    root.id+" | "
                            +root.name+" | "
                            +root.complaint+" | "
                            +root.status
            );

            inorder(root.right);
        }
    }

    public static void run(){
        loadFromDatabase();

        while(true){

            System.out.println(
                    "\n--- Complaint Management ---"
            );

            System.out.println(
                    "1.Add Complaint"
            );

            System.out.println(
                    "2.Search Complaint"
            );

            System.out.println(
                    "3.View Complaints"
            );

            System.out.println(
                    "4.Back"
            );

            int ch=sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:

                    System.out.print(
                            "Complaint ID: "
                    );

                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.print(
                            "Citizen Name: "
                    );

                    String name=
                            sc.nextLine();

                    System.out.print(
                            "Complaint Type: "
                    );

                    String comp=
                            sc.nextLine();

                    System.out.print(
                            "Status: "
                    );

                    String status=
                            sc.nextLine();

                    if (saveToDatabase(id, name, comp, status)) {
                        root=insert(
                                root,
                                id,
                                name,
                                comp,
                                status
                        );
                        System.out.println(
                                "Complaint Added"
                        );
                    } else {
                        System.out.println(
                                "Failed to add complaint (Check if ID already exists)."
                        );
                    }

                    break;

                case 2:

                    System.out.print(
                            "Enter ID: "
                    );

                    int sid=
                            sc.nextInt();

                    Node r=
                            search(root,sid);

                    if(r!=null){

                        System.out.println(
                                r.id+" | "
                                        +r.name+" | "
                                        +r.complaint+" | "
                                        +r.status
                        );
                    }
                    else{

                        System.out.println(
                                "Complaint Not Found"
                        );
                    }

                    break;

                case 3:

                    System.out.println(
                            "\nAll Complaints"
                    );

                    inorder(root);

                    break;

                case 4:
                    return;
            }
        }
    }
}