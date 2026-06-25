import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("      CIVICEYE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Incident Management (BST)");
            System.out.println("2. Complaint Management (AVL)");
            System.out.println("3. Complaint Analytics (Segment Tree)");
            System.out.println("4. Revenue Statistics (Fenwick Tree)");
            System.out.println("5. Area Inspection Network (BFS/DFS)");
            System.out.println("6. Utility Network Planning (MST)");
            System.out.println("7. Emergency Route Finder (Dijkstra)");
            System.out.println("8. Traffic Route Analysis (Bellman Ford)");
            System.out.println("9. City Route Matrix (Floyd Warshall)");
            System.out.println("10. Repair Scheduling (Topological Sort)");
            System.out.println("11. Incident Sorting (Merge Sort)");
            System.out.println("12. Severity Ranking (Quick Sort)");
            System.out.println("13. Emergency Priority Queue (Heap)");
            System.out.println("14. Complaint ID Sorting (Radix Sort)");
            System.out.println("15. Field Repair Team Scheduling (Greedy)");
            System.out.println("16. Infrastructure Repair Budget Planning (0/1 Knapsack)");
            System.out.println("17. Exit");

            System.out.print("\nEnter Choice: ");

            int ch;

            try {
                ch = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                sc.nextLine();
                continue;
            }

            switch (ch) {

                case 1:
                    BSTIncidentManagement.run();
                    break;

                case 2:
                    AVLComplaintManagement.run();
                    break;

                case 3:
                    SegmentTreeAnalytics.run();
                    break;

                case 4:
                    FenwickStatistics.run();
                    break;

                case 5:
                    GraphBFSDFS.run();
                    break;

                case 6:
                    MSTNetwork.run();
                    break;

                case 7:
                    DijkstraRoute.run();
                    break;

                case 8:
                    BellmanFordRoute.run();
                    break;

                case 9:
                    FloydWarshallRoute.run();
                    break;

                case 10:
                    TopologicalRepairSchedule.run();
                    break;

                case 11:
                    MergeSortIncidents.run();
                    break;

                case 12:
                    QuickSortSeverity.run();
                    break;

                case 13:
                    HeapPriorityQueue.run();
                    break;

                case 14:
                    RadixSortComplaints.run();
                    break;

                case 15:
                    ActivitySelection.run();
                    break;

                case 16:
                    InfrastructureBudget.run();
                    break;

                case 17:
                    System.out.println("\nThank you for using CivicEye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
    }
}