package com.moviegore.model;

import java.util.List;

public class Movie {

    private Long id;
    private String title;
    private int year;
    private List<String> genres;
    private String director;
    private String posterUrl;
    private String description;

    // Gore rating on a 0-10 scale:
    // 0-2  = None/Minimal   (family friendly)
    // 3-4  = Mild           (some blood, non-graphic violence)
    // 5-6  = Moderate       (visible wounds, moderate violence)
    // 7-8  = High           (graphic violence, dismemberment)
    // 9-10 = Extreme        (torture porn / splatter horror)
    private double goreRating;

    private double imdbRating;

    public Movie() {
    }

    public Movie(Long id, String title, int year, List<String> genres, String director,
                 String posterUrl, String description, double goreRating, double imdbRating) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.genres = genres;
        this.director = director;
        this.posterUrl = posterUrl;
        this.description = description;
        this.goreRating = goreRating;
        this.imdbRating = imdbRating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getGoreRating() {
        return goreRating;
    }

    public void setGoreRating(double goreRating) {
        this.goreRating = goreRating;
    }

    public double getImdbRating() {
        return imdbRating;
    }

    public void setImdbRating(double imdbRating) {
        this.imdbRating = imdbRating;
    }

    public String getGoreCategory() {
        if (goreRating <= 2) return "None/Minimal";
        if (goreRating <= 4) return "Mild";
        if (goreRating <= 6) return "Moderate";
        if (goreRating <= 8) return "High";
        return "Extreme";
    }
}
