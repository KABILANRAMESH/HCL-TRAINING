
public class Student {
    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;
    private final double mark1;
    private final double mark2;
    private final double mark3;

    public Student(int studentId, String studentName, String department,
                   int semester, double mark1, double mark2, double mark3) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getTotalMarks() {
        return mark1 + mark2 + mark3;
    }

    public double getAverage() {
        return getTotalMarks() / 3;
    }

    public double getPercentage() {
        return getAverage();
    }

    @Override
    public String toString() {
        return studentId + " | " + studentName + " | " +
                department + " | " + semester + " | " +
                getTotalMarks() + " | " +
                String.format("%.2f", getPercentage()) + "%";
    }
}
