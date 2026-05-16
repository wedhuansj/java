package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Kiểm tra một phần tử có tồn tại trong ArrayList hay không
public class arrayListFind {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < nn; ++i)
            n.add(inp.nextInt());
        System.out.print("Nhập số cần tìm: ");
        int find = inp.nextInt();
        boolean found = false;
        for (int i = 0; i < nn; ++i) {
            if (n.get(i) == find) {
                found = true;
                break;
            }
        }
        if (!found) System.out.print("Số " + find + " không tim thấy trong mảng");
        else System.out.print("Số " + find + " tim thấy trong mảng");
    }
}