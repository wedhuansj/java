package BT;
import java.util.*;
import java.io.*;
// De: Kiểm tra số chẵn hay lẻ
public class kiemTraSoChanSoLe {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập 1 số: ");
        int n = inp.nextInt();
        if (n % 2 == 0) System.out.print("Đây là một số chẵn");
        else System.out.print("Đây là một số lẻ");
    }
}