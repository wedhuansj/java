package BT;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// Đề: Lưu điểm số học sinh trong HashMap<String, Integer> và tìm học sinh có điểm cao nhất
public class diemHS {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        System.out.print("Nhập số học sinh: ");
        int n = inp.nextInt();
        inp.nextLine();
        String ten = "";
        int diem = Integer.MIN_VALUE;
        for (int i = 0; i < n; ++i) {
            System.out.print("Nhập tên học sinh thứ " + (i+1) + ": ");
            String name = inp.nextLine();
            System.out.print("Nhập điểm: ");
            int score = inp.nextInt();
            inp.nextLine();
            map.put(name, score);
            if (score > diem) {
                ten = name;
                diem = score;
            }
        }
        System.out.print("Học sinh có số điểm cao nhất là " + ten + " với số điểm " + diem);
    }
}