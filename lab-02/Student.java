public class Student {
    // Attributes (Instance Fields)
    String name;
    double score;

    // Method: Calculate grade
    String calculateGrade() {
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

    // Method: Display student information
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("---------------------");
    }
}