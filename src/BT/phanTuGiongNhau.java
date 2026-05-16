package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tìm phần tử trùng nhau giữa hai ArrayList
public class phanTuGiongNhau {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<Integer> array1 = new ArrayList<Integer>();
        ArrayList<Integer> array2 = new ArrayList<Integer>();
        System.out.print("Nhập số lượng phần tử của mảng đầu: ");
        int n1 = inp.nextInt();
        inp.nextLine();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < n1; ++i)
            array1.add(inp.nextInt());
        System.out.print("Nhập số lượng phần tử của mảng thứ hai: ");
        int n2 = inp.nextInt();
        inp.nextLine();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < n2; ++i)
            array2.add(inp.nextInt());
        boolean found = false;
        int cnt= 0;
        System.out.print("Phần tử trùng nhau trong hai mảng: ");
        for (int i = 0; i < n1; ++i) {
            if (array1.get(i) == array2.get(cnt++)) {
                System.out.print(array1.get(i) + " ");
                found = true;
            }
        }
        if (!found) System.out.print("Không có phần tử trùng nhau trong 2 mảng");
    }
}