public class Student {

    private String name;
    private double[] marks;
    private static final int SUBJECT_COUNT = 5;

    public Student(String name) {
        this.name = name;
        this.marks = new double[SUBJECT_COUNT];
    }

    public String getName() {
        return name;
    }

    public double[] getMarks() {
        return marks;
    }

    public void setMark(int index, double value) {
        marks[index] = value;
    }

    public double calculateAverage() {
        double sum = 0;
        for (double m : marks) {
            sum += m;
        }
        return sum / SUBJECT_COUNT;
    }

    public String getGrade() {
        double avg = calculateAverage();

        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }
}
