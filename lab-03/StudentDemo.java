public class StudentDemo {
    public static void main(String[] args) {
        // สร้าง Object โดยเรียกใช้ Constructor
        Student student1 = new Student("Alice", 85);
        student1.displayInfo();

        Student student2 = new Student("Nay", 90);
        student2.displayInfo();
    }
}