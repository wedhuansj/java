package BT;

import java.util.ArrayList;
import java.util.Scanner;

import static jdk.internal.icu.text.UTF16.charAt;

// Đề: Đếm số lần xuất hiện của một ký tự trong chuỗi
public class freqXuatHienChuoi {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        int[] cnt = new int[256];
        System.out.print("Nhập chuỗi: ");
        String s = inp.nextLine();
        for (int i = 0; i < s.length(); ++i)
            cnt[(int)s.charAt(i)]++;
        for (int i = 0; i < 256; ++i) {
            if (cnt[i] > 0) {
                System.out.println("Số lần xuất hiện của ký tự " + (char)i + " là: " + cnt[i]);
            }
        }
    }
}