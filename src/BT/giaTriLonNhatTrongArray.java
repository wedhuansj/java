package BT;

import java.util.Scanner;
// Đề: Tìm giá trị lớn nhất trong mảng
public class giaTriLonNhatTrongArray {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = inp.nextInt();
        long mx = (long)-1e18;
        for (int i = 0; i < n; ++i) {
            int x = inp.nextInt();
            if (x > mx) mx = x;
        }
        System.out.print("Phần tử lớn nhất trong mảng là " + mx);
    }
}