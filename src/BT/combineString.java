package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tạo một ArrayList chứa các số nguyên và in ra tất cả các phần tử
public class combineString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi 1: ");
        String s1 = inp.nextLine();
        System.out.print("Nhập chuỗi 2: ");
        String s2 = inp.nextLine();
        System.out.print("Kết quả nối 2 chuỗi: " + (s1+s2));
    }
}