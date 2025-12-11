package FinalProject.domain;

public class MovieVO {
    private int movieId;
    private String title;
    private String director;
    private String actor;
    private String genre;

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
}