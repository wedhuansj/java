package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Nhập một chuỗi và in ra ký tự đầu tiên và ký tự cuối cùng
public class stringfirstlastchar {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        System.out.print("Ký tự đầu tiên của chuỗi la " + s.charAt(0) + " và kí tự cuỗi là " + s.charAt(s.length()-1));
    }
}