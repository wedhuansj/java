package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Kiểm tra xem một chuỗi bắt đầu hoặc kết thúc bằng ký tự hoặc từ cụ thể (startsWith, endsWith)
public class startendstring {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        System.out.print("Kiểm tra chuỗi bắt đầu bẳng: ");
        String st = inp.nextLine();
        System.out.print("Kiểm tra chuỗi kết thúc đầu bẳng: ");
        String end = inp.nextLine();
        if (s.startsWith(st))
            System.out.println("Chuỗi có bắt đầu bằng " + st);
        else
            System.out.println("Chuỗi không có bắt đầu bằng " + st);
        if (s.endsWith(end))
            System.out.println("Chuỗi có kết thúc bằng " + end);
        else System.out.println("Chuỗi không có kết thúc bằng " + end);
    }
}