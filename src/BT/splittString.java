package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tách một chuỗi thành mảng các từ sử dụng split()
public class splittString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        String[] word = s.split("\\s+");
        System.out.print("Chuỗi đã được tách: ");
        for (String words : word)
            System.out.println(words);
    }
}