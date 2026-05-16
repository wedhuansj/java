package BT;
import java.util.Scanner;
public class bangCuuChuong {
    // Đề: In bảng cửu chương từ 1 đến 10
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Bảng cửu chương từ 1-10:");
        for (int i = 1; i <= 10; ++i) {
            for (int j = 1; j <= 10; ++j) {
                System.out.println(i + " x " + j + " = " + i*j);
            }
            System.out.println();
        }
    }
}