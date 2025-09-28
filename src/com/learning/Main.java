package com.learning;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- เริ่มต้นการทดสอบกระปุกออมสิน ---");
        PiggyBank porjaiPiggy = new PiggyBank("น้องพอใจ");
        System.out.println("สร้างกระปุกออมสินของ '" + "น้องพอใจ" + "' เรียบร้อยแล้ว");

        System.out.print("ตรวจสอบยอดเงินเริ่มต้น: ");
        porjaiPiggy.showMoney();

        System.out.println("\n--- เริ่มหยอดเงิน ---");

        porjaiPiggy.addMoney(20.0);
        porjaiPiggy.addMoney(50.0);
        porjaiPiggy.addMoney(30.0);

        System.out.println("\n--- ตรวจสอบยอดเงินล่าสุด ---");

        System.out.print("ตรวจสอบยอดเงินหลังจากหยอดเงินแล้ว: ");
        porjaiPiggy.showMoney();
    }
}
