package com.learning;

public class piggybank {
    // Fields
    private final String ownerName;// ชื่อเจ้าของกระปุก
    private double money;     // จำนวนเงินในกระปุก

    // Constructor
    public piggybank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0; // เริ่มต้นด้วยเงิน 0 เสมอ
    }

    // Method เพิ่มเงิน
    public void addMoney(double amount) {
        this.money += amount;
        System.out.println("หย่อนเงินใส่กระปุกของ " + ownerName + " จำนวน " + amount + " บาท");
    }

    // Method แสดงเงินทั้งหมด
    public void showMoney() {
        System.out.println("กระปุกของ " + ownerName + " มีเงินทั้งหมด " + money + " บาท");
    }
}