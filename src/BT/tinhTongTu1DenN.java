package BT;

import java.util.Scanner;
// Đề: Tính tổng các số từ 1 đến N
public class tinhTongTu1DenN {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 1 số: ");
        int n = inp.nextInt();
        long ans = 1;
        for (int i = 2; i <= n; ++i)
            ans += i;
        System.out.print("Tổng từ 1 đến " + n + " là " + ans);
    }
}