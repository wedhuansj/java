package BT;

import java.util.ArrayList;
import java.util.Scanner;

// Đề: Tách các chuỗi từ một ArrayList<String> thành các nhóm theo độ dài
public class splitString {
    private static void print(String s, int begin, int end) {
        for (int i = begin; i < end; ++i)
            System.out.print(s.charAt(i));
    }
    static Scanner inp = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<String> array = new ArrayList<String>();
        System.out.print("Nhập số lượng chuỗi: ");
        int n = inp.nextInt();
        inp.nextLine();
        System.out.print("Nhập mảng: ");
        for (int i = 0; i < n; ++i)
            array.add(inp.nextLine());
        System.out.print("Nhập độ dài tách chuỗi: ");
        int len = inp.nextInt();
        for (int i = 0; i < n; ++i) {
            System.out.print("Chuỗi " + (i+1) + " đã được tách: ");
            String arr = array.get(i);
            int lenarr = array.get(i).length();
            for (int j = 0; j < lenarr; j += len) {
                print(arr, j, Math.min(j+len, lenarr));
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}