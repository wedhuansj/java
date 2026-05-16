package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Kiểm tra chuỗi có chứa một từ cụ thể hay không
public class containString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s= inp.nextLine();
        System.out.print("Nhập từ cần tìm: ");
        String word = inp.nextLine();
        if (s.contains(word))
            System.out.print("Từ " + word + " có nằm trong chuỗi " + s);
        else
            System.out.print("Từ " + word + " không nằm trong chuỗi " + s);
    }
}