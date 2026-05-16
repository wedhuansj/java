package BT;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Đề: Nhập danh sách tên học sinh, sắp xếp theo thứ tự chữ cái và in ra
public class danhSachHS {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số học sinh: ");
        ArrayList<String> array = new ArrayList<String>();
        int n = inp.nextInt();
        String dummy = inp.nextLine();
        System.out.print("Nhập các học sinh: ");
        for (int i = 0; i < n; ++i)
            array.add(inp.nextLine());
        array.sort(Comparator.naturalOrder());
        for (int i = 0; i < n; ++i)
            System.out.print(array.get(i) + " ");
    }
}