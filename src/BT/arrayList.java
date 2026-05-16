package BT;

import java.util.ArrayList;
import java.util.Scanner;
// Đề: Tạo một ArrayList chứa các số nguyên và in ra tất cả các phần tử
public class arrayList {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < nn; ++i)
            n.add(inp.nextInt());
        System.out.println("Các phần tử của mảng: ");
        for (int i = 0; i < nn; ++i)
            System.out.print(n.get(i) + " ");
    }
}