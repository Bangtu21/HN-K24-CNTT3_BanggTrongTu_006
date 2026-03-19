package ra.entity;

import java.util.Scanner;

public class Movie {
    private String movieId;
    private String movieName;
    private int duration;
    private int view;

    public Movie() {
    }

    public Movie(String movieId, String movieName, int duration, int view) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.duration = duration;
        this.view = view;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getView() {
        return view;
    }

    public void setView(int view) {
        this.view = view;
    }

    @Override
    public String toString() {
        return "Movie: " + "ID phim: " + movieId + "| Tên phim: " + movieName  + "| Thời lượng: " + duration + "| Lượt xem: " + view;
    }

    public void inputData(){
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Nhập ID phim: ");
        movieId = scanner.nextLine();
        if(movieId.isBlank()){
            System.out.println("ID phim không được bỏ trống. Hãy nhập lại");
            return;
        }
//        for (String mid: movieId.split(" ")){
//            if(mid.equalsIgnoreCase(movieId)){
//                System.out.println("ID đã tồn tại. Hãy nhập lại");
//                return;
//            }
//        }

        System.out.printf("Nhập tên phim: ");
        movieName = scanner.nextLine();
        System.out.printf("Nhập thời lượng phim(phút): ");
        duration = Integer.parseInt(scanner.nextLine());
        if (duration<0){
            System.out.println("Thời lượng phim phải lớn hơn 0. Hãy nhập lại");
            return;
        }
        System.out.printf("Nhập lượt xem: ");
        view = Integer.parseInt(scanner.nextLine());
        if (view<0){
            System.out.println("Số lượt xem phải lớn hơn 0. Hãy nhập lại");
            return;
        }
        Movie movieNew = new Movie(movieId, movieName, duration, view);
    }

    public void displayData(){
        System.out.println("=============================================");
        System.out.println("ID: " + movieId + "| Tên: "+movieName+"| Thời lượng: "+duration+"| View: "+view);
        System.out.println("=============================================");
    }
}
