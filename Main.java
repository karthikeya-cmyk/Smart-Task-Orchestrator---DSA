import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=== Smart Task Orchestrator CLI ===");

        do {
            System.out.println("\n1. Add Task | 2. Process Next | 3. Search ID | 4. Undo | 5. View All | 0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: "); String name = sc.nextLine();
                    System.out.print("Enter Priority (1-5): "); int p = sc.nextInt();
                    scheduler.addTask(id, name, p);
                    break;
                case 2:
                    scheduler.processNext();
                    break;
                case 3:
                    System.out.print("Enter ID to search: "); int sId = sc.nextInt();
                    scheduler.search(sId);
                    break;
                case 4:
                    scheduler.undo();
                    break;
                case 5:
                    scheduler.displayAll();
                    break;
            }
        } while (choice != 0);
        sc.close();
    }
}