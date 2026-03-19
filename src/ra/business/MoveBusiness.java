package ra.business;

import ra.entity.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MoveBusiness {
    Scanner sc = new Scanner(System.in);
    Movie movie = new Movie();
    List<Movie> movies = new ArrayList<>();

    //Hiển thị danh sách tất cả phim
    public void showAllMovies(){
        if(movies.isEmpty()){
            System.out.println("Danh sách phim rỗng");
            return;
        }
        for(Movie m : movies){
            System.out.println(m.toString());
        }
    }

    //Thêm mới phim
    public void addMovie(){
        movie.inputData();
        movies.add(movie);
        System.out.println("Thêm phim thành công");
    }

    //Tìm kiếm theo tên
    public void searchMovieByName(){
        System.out.printf("Nhập tên phim bạn muốn tìm: ");
        String name = sc.nextLine();
        movies.stream()
                .filter(movie1 -> movie.getMovieName().equalsIgnoreCase(name))
                .findFirst()
                .ifPresent(movie -> {
                    System.out.println(movie.toString());
                });
    }

    //Sắp xếp giảm dần theo lượt xem
    public void sortMovies(){
        System.out.println("==Sắp xếp phim giảm dần theo lượt xem (view)==");
        movies.stream().sorted().forEach(System.out::println);
    }

    //Lọc view >= 1000
//    public void filterMovies(){
//        movies.stream().filter(movies.)
//    }

    //Xóa phim
    public void deleteMovie(){
        System.out.printf("Nhập mã phim bạn muốn xóa: ");
        String movId = sc.nextLine();
        movies.remove(movie);
    }
}
