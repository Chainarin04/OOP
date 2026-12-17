public class BankDemo {
    public static void main(String[] args) {
        // สร้าง Object บัญชีธนาคาร 3 คน
        BankAccount acc1 = new BankAccount("Alice", 1000.0);
        BankAccount acc2 = new BankAccount("Bob", 500.0);
        BankAccount acc3 = new BankAccount("Nay", 200.0);

        // --- เหตุการณ์ของคนที่ 1: Alice ---
        System.out.println("=== บัญชีของ: " + acc1.getAccountName() + " ===");
        System.out.println("ยอดเงินเริ่มต้น: " + acc1.getBalance() + " บาท");
        acc1.deposit(500.0); // ฝากเงินปกติ
        acc1.withdraw(300.0); // ถอนเงินปกติ
        acc1.withdraw(2000.0); // ลองถอนเกินยอดเงินที่มี
        System.out.println("ยอดเงินคงเหลือ: " + acc1.getBalance() + " บาท\n");

        // --- เหตุการณ์ของคนที่ 2: Bob ---
        System.out.println("=== บัญชีของ: " + acc2.getAccountName() + " ===");
        System.out.println("ยอดเงินเริ่มต้น: " + acc2.getBalance() + " บาท");
        acc2.deposit(-100.0); // ลองฝากเงินติดลบ (ต้องไม่ผ่าน)
        acc2.deposit(1000.0); // ฝากเงินเพิ่ม
        acc2.withdraw(1500.0); // ถอนเงินหมดบัญชีพอดี
        System.out.println("ยอดเงินคงเหลือ: " + acc2.getBalance() + " บาท\n");

        // --- เหตุการณ์ของคนที่ 3: Nay ---
        System.out.println("=== บัญชีของ: " + acc3.getAccountName() + " ===");
        System.out.println("ยอดเงินเริ่มต้น: " + acc3.getBalance() + " บาท");
        acc3.withdraw(500.0); // ลองถอนเกินยอดตั้งแต่ครั้งแรก
        acc3.deposit(300.0); // ฝากเงินเพิ่มให้พอถอน
        acc3.withdraw(400.0); // ถอนเงินอีกครั้ง (รอบนี้ผ่าน)
        System.out.println("ยอดเงินคงเหลือ: " + acc3.getBalance() + " บาท");
    }
}