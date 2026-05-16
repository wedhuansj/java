package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Nhập một chuỗi và in ra chiều dài của nó
public class stringLen {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        System.out.print("Độ dài của chuỗi: " + s.length());
    }
}