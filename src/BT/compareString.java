package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: So sánh hai chuỗi không phân biệt chữ hoa chữ thường
public class compareString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuôi 1: ");
        String s1 = inp.nextLine();
        s1 = s1.toLowerCase();
        System.out.print("Nhập chuỗi 2: ");
        String s2 = inp.nextLine();
        s2 = s2.toUpperCase();
        if (s1.equals(s2))
            System.out.print("Hai chuỗi giống nhau");
        else
            System.out.print("Hai chuỗi khác nhau");
    }
}