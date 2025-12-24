import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        boolean running = true;

        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = getValidInt(sc, 1, 6);

            switch (choice) {
                case 1 -> manager.addStudentMarks();
                case 2 -> manager.viewAllStudents();
                case 3 -> manager.calculateAverages();
                case 4 -> manager.findTopPerformers();
                case 5 -> manager.generateReport();
                case 6 -> {
                    running = false;
                    manager.closeScanner();
                    System.out.println("Thank you for using the system!");
                }
            }
        }
        sc.close();
    }

    private static int getValidInt(Scanner sc, int min, int max) {
        while (true) {
            try {
                int val = sc.nextInt();
                sc.nextLine();
                if (val >= min && val <= max) return val;
                System.out.print("Enter between " + min + " and " + max + ": ");
            } catch (Exception e) {
                System.out.print("Invalid input! Enter number: ");
                sc.nextLine();
            }
        }
    }
}
