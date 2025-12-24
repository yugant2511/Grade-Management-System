import java.util.Scanner;

public class GradeManager {

    private Student[] students;
    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;
    private int studentCount;
    private Scanner scanner;

    public GradeManager() {
        students = new Student[MAX_STUDENTS];
        studentCount = 0;
        scanner = new Scanner(System.in);
    }

    public void addStudentMarks() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum student limit reached!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        Student student = new Student(name);

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

        for (int i = 0; i < SUBJECT_COUNT; i++) {
            System.out.print(subjects[i] + ": ");
            student.setMark(i, getValidMark());
        }

        students[studentCount++] = student;
        System.out.println("✅ Student marks added successfully!");
    }

    public void viewAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-20s %-10s %-10s %-10s %-10s %-10s %-10s%n",
                "Name", "Math", "Sci", "Eng", "Hist", "Comp", "Avg");

        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            double[] m = s.getMarks();

            System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f%n",
                    s.getName(), m[0], m[1], m[2], m[3], m[4], s.calculateAverage());
        }
    }

    public void calculateAverages() {
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%s → Avg: %.2f | Grade: %s%n",
                    s.getName(), s.calculateAverage(), s.getGrade());
        }
    }

    public void findTopPerformers() {
        if (studentCount == 0) {
            System.out.println("No data available!");
            return;
        }

        double highest = students[0].calculateAverage();
        int index = 0;

        for (int i = 1; i < studentCount; i++) {
            double avg = students[i].calculateAverage();
            if (avg > highest) {
                highest = avg;
                index = i;
            }
        }

        System.out.println("🏆 Top Performer:");
        System.out.println("Name: " + students[index].getName());
        System.out.println("Average: " + highest);
        System.out.println("Grade: " + students[index].getGrade());
    }

    public void generateReport() {
        System.out.println("\n📊 PERFORMANCE REPORT");
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%-20s Avg: %-6.2f Grade: %s%n",
                    s.getName(), s.calculateAverage(), s.getGrade());
        }
    }

    private double getValidMark() {
        while (true) {
            try {
                double mark = scanner.nextDouble();
                scanner.nextLine();
                if (mark >= 0 && mark <= 100) return mark;
                System.out.print("Enter mark between 0-100: ");
            } catch (Exception e) {
                System.out.print("Invalid input! Enter number: ");
                scanner.nextLine();
            }
        }
    }

    public void closeScanner() {
        scanner.close();
    }
}
