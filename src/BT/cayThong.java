package BT;

import java.util.Scanner;
// Đề: Vẽ Cây thông
public class cayThong {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 1 số: ");
        int n = inp.nextInt();
        for (int i = 0; i <= n; ++i) {
            for (int j = 0; j < n-i; ++j) System.out.print(" ");
            for (int j = 0; j < i*2-1; ++j) System.out.print("*");
            System.out.println();
        }
        for (int j = 0; j < 2; ++j) {
            for (int i = 0; i <= (n*2)/2-2; ++i) System.out.print(" ");
            System.out.println("|");
        }
    }
}