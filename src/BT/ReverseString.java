package BT;

import java.util.Scanner;
// Đề: Đảo ngược chuỗi nhập từ bàn phím
public class ReverseString {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 1 chuoi: ");
        String s = inp.nextLine();
        System.out.print("Chuỗi đảo ngược: ");
        for (int i = s.length()-1; i >= 0; --i)
            System.out.print(s.charAt(i));
    }
}