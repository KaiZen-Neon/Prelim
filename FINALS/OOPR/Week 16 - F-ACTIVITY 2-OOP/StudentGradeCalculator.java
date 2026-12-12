
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String id, String name, double quiz, double exam) {
        super(id, name);
        this.quizScore = quiz;
        this.examScore = exam;
    }

    @Override
    public double calculateGrade() {
        return quizScore * 0.40 + examScore * 0.60;
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String id, String name, double activity, double practical) {
        super(id, name);
        this.activityScore = activity;
        this.practicalScore = practical;
    }

    @Override
    public double calculateGrade() {
        return activityScore * 0.50 + practicalScore * 0.50;
    }
}

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Student[] students = {
            new LectureStudent("S101", "Mia", 80, 90),
            new LabStudent("S102", "Leo", 85, 95)
        };

        for (Student s : students) {
            System.out.printf("%s | %s | %.2f%n",
                    s.getStudentId(), s.getName(), s.calculateGrade());
        }
    }
}
