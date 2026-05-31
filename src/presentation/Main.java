package presentation;

import model.MovieManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieManagement manager = new MovieManagement();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n========== QUẢN LÝ PHIM ==========");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Tiêu đề: "); String t = sc.nextLine();
                        System.out.print("Đạo diễn: "); String d = sc.nextLine();
                        System.out.print("Năm phát hành: "); int y = Integer.parseInt(sc.nextLine());
                        if (t.isEmpty()) throw new Exception("Tiêu đề không được để trống!");
                        manager.addMovie(t, d, y);
                        break;
                    case 2:
                        manager.listMovies();
                        break;
                    case 3:
                        System.out.print("Nhập ID cần sửa: "); int idU = Integer.parseInt(sc.nextLine());
                        System.out.print("Tiêu đề mới: "); String tU = sc.nextLine();
                        System.out.print("Đạo diễn mới: "); String dU = sc.nextLine();
                        System.out.print("Năm mới: "); int yU = Integer.parseInt(sc.nextLine());
                        manager.updateMovie(idU, tU, dU, yU);
                        break;
                    case 4:
                        System.out.print("Nhập ID cần xóa: "); int idD = Integer.parseInt(sc.nextLine());
                        manager.deleteMovie(idD);
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số hợp lệ!");
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
            }
        }
        sc.close();
    }
}
