package BT;

import java.util.Scanner;
// Đề: Vẽ tan giác can rỗng
public class tamGiacCanRong {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 1 số: ");
        int n = inp.nextInt();
        for (int d = 0; d < n; ++d) {
            for (int j = 0; j < n-d; ++j)
                System.out.print(" ");
            if (d == 0) {System.out.println("*"); continue;}
            System.out.print("*");
            if (d == n-1) {
                for (int j = 0; j < d; ++j)
                    System.out.print(" *");
            }
            else {
                for (int i = 0; i < d*2-1; ++i)
                    System.out.print(" ");
                System.out.println("*");
            }
        }
    }
}