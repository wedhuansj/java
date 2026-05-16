package BT;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

// Đề: Xóa các phần tử trùng lặp trong ArrayList sử dụng HashSet
public class hashSet {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        HashSet<Integer> n2 = new HashSet<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < nn; ++i) {
            n.add(inp.nextInt());
            n2.add(n.get(i));
        }
        System.out.print("Mảng không có phần tử trùng lặp: ");
        for (int i : n2) {
            System.out.print(i + " ");
        }
    }
}