package com.learning;

public class PiggyBank {

    private String ownerName;
    private double money;

    public PiggyBank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            this.money += amount;
            System.out.println("หยอดเงินใส่กระปุกของ " + this.ownerName + " จํานวน " + amount + " บาท");
        } else {
            System.out.println("ไม่สามารถเพิ่มเงินจำนวนติดลบหรือศูนย์ได้");
        }
    }

    public void showMoney() {
        System.out.println("กระปุกของ " + this.ownerName + " มีเงินทั้งหมด " + this.money + " บาท");
    }
}