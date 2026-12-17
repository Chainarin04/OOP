public class Student {

    private String name;
    private double score;

    // ตัวสำคัญ
    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String calculateGrade() {
        if (score >= 80)
            return "A";
        if (score >= 70)
            return "B";
        if (score >= 60)
            return "C";
        if (score >= 50)
            return "D";
        return "F";
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("---------------------");
    }
}