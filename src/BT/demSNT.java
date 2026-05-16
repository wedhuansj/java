package BT;

import java.util.Scanner;
// Đề: Đếm các số nguyên tố trong khoảng từ 1 đến N
public class demSNT {
    static Scanner inp = new Scanner(System.in);
    private static boolean prime(int n) {
        if (n % 2 == 0) return false;
        for (int i = 3; i*i <= n; i += 2)
            if (n % i == 0) return false;
        return true;
    }
    public static void main(String[] args) {
        System.out.print("Nhập 1 số: ");
        int n = inp.nextInt();
        int ans = 1;
        for (int i = 3; i <= n; ++i) {
            if (prime(i)) ++ans;
        }
        System.out.print("Từ 1 đến " + n + " có " + ans + " số nguyên tố");
    }
}