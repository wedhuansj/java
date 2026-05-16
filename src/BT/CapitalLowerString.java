package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Chuyển tất cả ký tự trong chuỗi thành chữ hoa hoặc chữ thường
public class CapitalLowerString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        System.out.print("Chuyển chuỗi thành in hoa hay thường? (true nếu in hoa, false nếu in thường): ");
        String in = inp.nextLine();
        if ("true".equals(in)) {
            s = s.toUpperCase();
            System.out.print("Chuỗi in hoa: " + s);
        }
        else if ("false".equals(in)) {
            s = s.toLowerCase();
            System.out.print("Chuỗi in thường: " + s);
        }
    }
}