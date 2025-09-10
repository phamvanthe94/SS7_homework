package SS7_ex04;

public class Student {
    // attribute
    private String name;
    private int age;
    private String className;
    private double avgScore;

    // Parameterized Constructor
    public Student(String name, int age, String className, double avgScore) {
        this.name = name;
        this.age = age;
        this.className = className;
        this.avgScore = avgScore;
    }

    // method

    public double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(double avgScore) {
        this.avgScore = avgScore;
    }

    public void displayInfo() {
        System.out.println("Tên: " + name + ", Tuổi: " + age + ", Lớp: " + className + ", Điểm trung bình: " + avgScore);
    }
}
