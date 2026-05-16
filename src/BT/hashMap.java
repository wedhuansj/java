package BT;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

// Đề: Đếm số lần xuất hiện của từng phần tử trong ArrayList sử dụng HashMap
public class hashMap {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập so phan tử của mảng: ");
        int n = inp.nextInt();
        System.out.print("Nhap mảng: ");
        HashMap<Integer, Integer> map = new HashMap<>();
        int mx = (int)-1e9;
        int mn = (int)1e9;
        for (int i = 0; i < n; ++i) {
            int val = inp.nextInt();
            if (map.get(val) == null)
                map.put(val, 1);
            else
                map.put(val, map.get(val)+1);
            if (val > mx) mx = val;
            if (val < mn) mn = val;
        }
        for (int i = mn; i <= mx; ++i) {
            if (map.get(i) != null) {
                System.out.println("Số lần xuất hiện của số " + i + " là: " + map.get(i));
            }
        }
    }
}