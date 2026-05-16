package BT;

import java.util.Scanner;
// Đề: Tìm số lớn nhất trong 3 số nhập từ bàn phím
public class soLonNhat {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 3 số: ");
        long n1 = inp.nextInt(); long n2 = inp.nextInt(); long n3 = inp.nextInt();
        System.out.print("Số lớn nhất trong 3 số là " + Math.max(n1, Math.max(n2, n3)));
    }
}