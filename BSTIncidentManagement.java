import java.util.Scanner;
import java.sql.*;

public class BSTIncidentManagement {

    static class Node {

        int id;
        String issue;

        Node left, right;

        Node(int id, String issue) {
            this.id = id;
            this.issue = issue;
        }
    }

    static Node root = null;
    static Scanner sc = new Scanner(System.in);

    static void loadFromDatabase() {
        root = null;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, issue FROM incidents ORDER BY id")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String issue = rs.getString("issue");
                root = insert(root, id, issue);
            }
        } catch (SQLException e) {
            System.err.println("Error loading incidents from database: " + e.getMessage());
        }
    }

    static boolean saveToDatabase(int id, String issue) {
        String sql = "INSERT INTO incidents (id, issue) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, issue);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Database error adding incident: " + e.getMessage());
            return false;
        }
    }

    static boolean deleteFromDatabase(int id) {
        String sql = "DELETE FROM incidents WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affected = pstmt.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            System.err.println("Database error deleting incident: " + e.getMessage());
            return false;
        }
    }

    static Node insert(Node root, int id, String issue) {

        if(root == null)
            return new Node(id, issue);

        if(id < root.id)
            root.left = insert(root.left, id, issue);

        else if(id > root.id)
            root.right = insert(root.right, id, issue);

        return root;
    }

    static Node search(Node root, int id) {

        if(root == null || root.id == id)
            return root;

        if(id < root.id)
            return search(root.left, id);

        return search(root.right, id);
    }

    static void inorder(Node root) {

        if(root != null){

            inorder(root.left);

            System.out.println(
                    "ID : " + root.id +
                    " | Issue : " + root.issue
            );

            inorder(root.right);
        }
    }

    static Node minValue(Node node){

        while(node.left != null)
            node = node.left;

        return node;
    }

    static Node delete(Node root, int id){

        if(root == null)
            return null;

        if(id < root.id)
            root.left = delete(root.left,id);

        else if(id > root.id)
            root.right = delete(root.right,id);

        else{

            if(root.left == null)
                return root.right;

            if(root.right == null)
                return root.left;

            Node temp = minValue(root.right);

            root.id = temp.id;
            root.issue = temp.issue;

            root.right =
                    delete(root.right,temp.id);
        }

        return root;
    }

    public static void run() {
        loadFromDatabase();

        while(true){

            System.out.println("\n--- Incident Management ---");
            System.out.println("1. Add Incident");
            System.out.println("2. Search Incident");
            System.out.println("3. View Incidents");
            System.out.println("4. Delete Incident");
            System.out.println("5. Back");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:

                    System.out.print("Incident ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Issue: ");
                    String issue = sc.nextLine();

                    if (saveToDatabase(id, issue)) {
                        root = insert(root, id, issue);
                        System.out.println("Incident Added");
                    } else {
                        System.out.println("Failed to add incident (Check if ID already exists).");
                    }
                    break;

                case 2:

                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    Node result =
                            search(root,sid);

                    if(result != null)
                        System.out.println(
                                "Found : "
                                        + result.issue
                        );
                    else
                        System.out.println(
                                "Not Found"
                        );

                    break;

                case 3:

                    System.out.println(
                            "\nAll Incidents"
                    );

                    inorder(root);

                    break;

                case 4:

                    System.out.print(
                            "Delete ID: "
                    );

                    int did = sc.nextInt();

                    if (deleteFromDatabase(did)) {
                        root = delete(root, did);
                        System.out.println("Deleted");
                    } else {
                        System.out.println("Incident not found or failed to delete.");
                    }

                    break;

                case 5:
                    return;
            }
        }
    }
}