package BT;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Đề: Sắp xếp một ArrayList các số theo thứ tự tăng dần
public class arrayListSort {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < nn; ++i)
            n.add(inp.nextInt());
        System.out.print("Mảng sắp xếp tăng dần: ");
        n.sort(Comparator.naturalOrder());
        for (int i = 0; i < nn; ++i)
            System.out.print(n.get(i) + " ");
    }
}