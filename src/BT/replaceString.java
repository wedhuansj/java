package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Thay thế tất cả ký tự hoặc từ trong chuỗi bằng ký tự hoặc từ khác (replace())
public class replaceString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        System.out.print("Nhập kí tự (hoặc từ) tìm: ");
        String find = inp.nextLine();
        System.out.print("Nhập kí tự (hoặc từ) thay thế: ");
        String replace = inp.nextLine();
        System.out.print("Chuỗi đã được thay thế: " + s.replace(find, replace));
    }
}