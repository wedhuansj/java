package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tìm giá trị lớn nhất trong ArrayList các số nguyên
public class arrayListMax {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        int mx = (int)-1e9;
        for (int i = 0; i < nn; ++i) {
            n.add(inp.nextInt());
            if (n.get(i) > mx) mx = n.get(i);
        }
        System.out.println("Các phần tử có giá trị lớn nhất trong mảng: " + mx);
    }
}