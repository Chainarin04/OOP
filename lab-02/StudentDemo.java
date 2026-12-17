public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();

        student1.name = "Alice";
        student1.score = 85;

        Student student2 = new Student();
        student2.name = "Nay";
        student2.score = 85;

        student1.displayInfo();
        student2.displayInfo();
    }
}