package ra.presentation;

import ra.business.MoveBusiness;
import ra.entity.Movie;

import java.util.Scanner;

public class MovieManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MoveBusiness moveBusiness = new MoveBusiness();
        int choice;
        do{
            System.out.println("""
                    **********QUẢN LÝ DANH MỤC PHIM**********
                    1. Hiển thị danh sách toàn bộ phim
                    2. Thêm mới phim
                    3. Cập nhật thông tin phim theo mã phim
                    4. Xóa phim theo mã phim
                    5. Tìm kiếm phim theo tên
                    6. Lọc danh sách phim thịnh hành (Lượt xem >= 1000)
                    7. Sắp xếp danh sách phim giảm dần theo lượt xem
                    8. Thoát
                    """);
            System.out.printf("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    moveBusiness.showAllMovies();
                    break;
                case 2:
                    moveBusiness.addMovie();
                    break;
                case 3:break;
                case 4:
                    moveBusiness.deleteMovie();
                    break;
                case 5:
                    moveBusiness.searchMovieByName();
                    break;
                case 6:break;
                case 7:
                    moveBusiness.sortMovies();
                    break;
                case 8:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }while(choice!=8);
    }
}
