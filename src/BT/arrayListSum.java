package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tính tổng các phần tử trong ArrayList
public class arrayListSum {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        int s = 0;
        for (int i = 0; i < nn; ++i) {
            n.add(inp.nextInt());
            s += n.get(i);
        }
        System.out.println("Tổng của các phần tử trong mảng: " + s);
    }
}