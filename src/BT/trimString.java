package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Xóa khoảng trắng thừa đầu và cuối chuỗi (trim())
public class trimString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s= inp.nextLine();
        System.out.print("Chuỗi đã được bỏ khoảng trắng thừa: " + s.trim());
    }
}