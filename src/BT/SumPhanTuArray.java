package BT;

import java.util.Scanner;
// Đề: Tính tổng các phần tử trong mảng
public class SumPhanTuArray {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = inp.nextInt();
        long ans = 0;
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < n; ++i) {
            int x = inp.nextInt();
            ans += x;
        }
        System.out.print("Tổng các phần tử trong mảng là " + ans);
    }
}