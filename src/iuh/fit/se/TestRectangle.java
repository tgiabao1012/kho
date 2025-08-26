package iuh.fit.se;
/**
 * @description Class
 * @author : Tran Gia Bao
 * @version 24.0.2
 * @created  26-Aug-2025 8:22:00 PM
 */

import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chiều dài: ");
        double length = sc.nextDouble();

        System.out.print("Nhập chiều rộng: ");
        double width = sc.nextDouble();

        try {
            Rectangle rect = new Rectangle(length,width);

            System.out.println("Chu vi: " + rect.getPerimeter());
            System.out.println("Diện tích: " + rect.getArea());
            System.out.println("Thông tin: " + rect.toString());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}