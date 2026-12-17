public class BankAccount {

    private String accountName;
    private double balance;

    // Constructor สำหรับกำหนดชื่อเจ้าของบัญชีและยอดเงินเริ่มต้น
    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    // เมธอดฝากเงิน deposit()
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("ฝากเงินสำเร็จ: " + amount + " บาท");
        } else {
            System.out.println("จำนวนเงินฝากต้องมากกว่า 0");
        }
    }

    // เมธอดถอนเงิน withdraw() (ไม่อนุญาตให้ถอนเกินยอดเงินที่มีอยู่)
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("ถอนเงินสำเร็จ: " + amount + " บาท");
        } else {
            System.out.println("ไม่สามารถถอนเงินได้ (ยอดเงินไม่เพียงพอหรือจำนวนไม่ถูกต้อง)");
        }
    }

    // เมธอด getBalance() เพื่อดูยอดเงิน
    public double getBalance() {
        return balance;
    }

    // เมธอดเสริมสำหรับแสดงชื่อเจ้าของบัญชี
    public String getAccountName() {
        return accountName;
    }
}