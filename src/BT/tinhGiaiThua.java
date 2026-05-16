package BT;
import java.util.*;
import java.io.*;
// Đề: Tính giai thừa của một số
public class tinhGiaiThua {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập một số tính giai thừa: ");
        int n = inp.nextInt();
        long ans = 1;
        if (n != 0 || n != 1)
            for (int i = 2; i <= n; ++i)
                ans *= (long)i;
        System.out.print("Giai thừa của số " + n + " là: " + ans);
    }
}