public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Alice";
        student.score = 85;

        Student student2 = new Student();
        student2.name = "Nay";
        student2.score = 90;

        Student student3 = new Student();
        student3.name = "off";
        student3.score = 75;

        String grade = student.calculateGrade();
        System.out.println(student.name + " ได้เกรด : " + grade);

        String grade2 = student2.calculateGrade();
        System.out.println(student2.name + " ได้เกรด : " + grade2);

        String grade3 = student3.calculateGrade();
        System.out.println(student3.name + " ได้เกรด : " + grade3);
    }
}