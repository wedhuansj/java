package BT;
import java.util.Scanner;
// Đề: Kiểm tra năm nhuận
public class KTNamNhuan {
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Nhập năm: ");
        long n = inp.nextInt();
        boolean nhuan = ((n % 4 == 0 && n % 100 != 0) || n % 400 == 0);
        if (!nhuan) System.out.print("Năm " + n + " không là năm nhuận");
        if (nhuan) System.out.print("Năm " + n + " là năm nhuận");
    }
}