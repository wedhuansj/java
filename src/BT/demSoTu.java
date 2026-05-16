package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Đếm số từ trong một chuỗi (các từ cách nhau bằng dấu cách)
public class demSoTu {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        int cnt;
        if (s.isEmpty()) cnt = 0;
        else {
            cnt = 1;
            for (int i = 0; i < s.length(); ++i)
                if (s.charAt(i) == ' ') ++cnt;
        }
        System.out.print("Số từ trong chuỗi là: " + cnt);
    }
}