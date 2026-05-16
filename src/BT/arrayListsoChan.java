package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tìm các số chẵn trong ArrayList và in ra
public class arrayListsoChan {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        ArrayList<Integer> n = new ArrayList<Integer>();
        int nn = inp.nextInt();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < nn; ++i)
            n.add(inp.nextInt());
        System.out.print("Số chẵn trong mảng: ");
        for (int i = 0; i < nn; ++i) {
            if (n.get(i) % 2 == 0)
                System.out.print(n.get(i) + " ");
        }
    }
}