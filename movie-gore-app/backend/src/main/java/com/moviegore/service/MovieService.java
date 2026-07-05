package com.moviegore.service;

import com.moviegore.model.Movie;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MovieService {

    private final List<Movie> movies = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public MovieService() {
        seedData();
    }

    public List<Movie> searchMovies(String query, Double minGore, Double maxGore,
                                     String genre, String sortBy, String sortDir) {
        List<Movie> result = new ArrayList<>(movies);

        if (query != null && !query.isBlank()) {
            String q = query.toLowerCase();
            result.removeIf(m -> !m.getTitle().toLowerCase().contains(q));
        }

        if (minGore != null) {
            result.removeIf(m -> m.getGoreRating() < minGore);
        }

        if (maxGore != null) {
            result.removeIf(m -> m.getGoreRating() > maxGore);
        }

        if (genre != null && !genre.isBlank() && !genre.equalsIgnoreCase("all")) {
            result.removeIf(m -> m.getGenres().stream()
                    .noneMatch(g -> g.equalsIgnoreCase(genre)));
        }

        Comparator<Movie> comparator = switch (sortBy == null ? "goreRating" : sortBy) {
            case "title" -> Comparator.comparing(Movie::getTitle, String.CASE_INSENSITIVE_ORDER);
            case "year" -> Comparator.comparingInt(Movie::getYear);
            case "imdbRating" -> Comparator.comparingDouble(Movie::getImdbRating);
            default -> Comparator.comparingDouble(Movie::getGoreRating);
        };

        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        result.sort(comparator);
        return result;
    }

    public Optional<Movie> getById(Long id) {
        return movies.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    public List<Movie> getAll() {
        return movies;
    }

    public Movie addMovie(Movie movie) {
        movie.setId(idCounter.incrementAndGet());
        movies.add(movie);
        return movie;
    }

    private void seedData() {
        addMovie(new Movie(null, "The Princess Bride", 1987, List.of("Adventure", "Comedy", "Family"),
                "Rob Reiner", "https://placehold.co/300x445?text=Princess+Bride",
                "A classic fairy-tale adventure with swashbuckling and romance.", 0.5, 8.0));

        addMovie(new Movie(null, "Jaws", 1975, List.of("Thriller", "Horror"),
                "Steven Spielberg", "https://placehold.co/300x445?text=Jaws",
                "A giant shark terrorizes a small beach town.", 3.5, 8.0));

        addMovie(new Movie(null, "The Shining", 1980, List.of("Horror", "Thriller"),
                "Stanley Kubrick", "https://placehold.co/300x445?text=The+Shining",
                "A family heads to an isolated hotel where a sinister presence influences the father.", 4.5, 8.4));

        addMovie(new Movie(null, "Alien", 1979, List.of("Horror", "Sci-Fi"),
                "Ridley Scott", "https://placehold.co/300x445?text=Alien",
                "The crew of a commercial spacecraft encounters a deadly extraterrestrial lifeform.", 6.0, 8.5));

        addMovie(new Movie(null, "The Thing", 1982, List.of("Horror", "Sci-Fi"),
                "John Carpenter", "https://placehold.co/300x445?text=The+Thing",
                "A shape-shifting alien creature infiltrates an Antarctic research station.", 8.0, 8.2));

        addMovie(new Movie(null, "Saw", 2004, List.of("Horror", "Thriller"),
                "James Wan", "https://placehold.co/300x445?text=Saw",
                "Two strangers wake up trapped in a room with a deadly puzzle to solve.", 7.5, 7.6));

        addMovie(new Movie(null, "Hereditary", 2018, List.of("Horror", "Drama"),
                "Ari Aster", "https://placehold.co/300x445?text=Hereditary",
                "A grieving family unravels dark secrets after the death of their grandmother.", 6.5, 7.3));

        addMovie(new Movie(null, "Terrifier 2", 2022, List.of("Horror", "Slasher"),
                "Damien Leone", "https://placehold.co/300x445?text=Terrifier+2",
                "Art the Clown returns to terrorize a teenage girl and her younger brother.", 10.0, 6.5));

        addMovie(new Movie(null, "Cannibal Holocaust", 1980, List.of("Horror"),
                "Ruggero Deodato", "https://placehold.co/300x445?text=Cannibal+Holocaust",
                "A rescue team searches the Amazon for a missing documentary crew.", 9.8, 5.9));

        addMovie(new Movie(null, "Toy Story", 1995, List.of("Animation", "Family", "Comedy"),
                "John Lasseter", "https://placehold.co/300x445?text=Toy+Story",
                "A cowboy doll is threatened when a new spaceman toy supplants him.", 0.0, 8.3));

        addMovie(new Movie(null, "Get Out", 2017, List.of("Horror", "Thriller", "Mystery"),
                "Jordan Peele", "https://placehold.co/300x445?text=Get+Out",
                "A young man uncovers a disturbing secret when he meets his girlfriend's family.", 4.0, 7.7));

        addMovie(new Movie(null, "Evil Dead", 2013, List.of("Horror"),
                "Fede Alvarez", "https://placehold.co/300x445?text=Evil+Dead",
                "Five friends head to a remote cabin, where they find a Book of the Dead.", 8.5, 6.5));

        addMovie(new Movie(null, "A Quiet Place", 2018, List.of("Horror", "Sci-Fi", "Thriller"),
                "John Krasinski", "https://placehold.co/300x445?text=A+Quiet+Place",
                "A family must live in silence to avoid mysterious creatures that hunt by sound.", 3.0, 7.5));

        addMovie(new Movie(null, "Martyrs", 2008, List.of("Horror"),
                "Pascal Laugier", "https://placehold.co/300x445?text=Martyrs",
                "A woman seeking revenge for her childhood torment uncovers a horrifying secret cult.", 9.5, 7.0));

        addMovie(new Movie(null, "Finding Nemo", 2003, List.of("Animation", "Family", "Adventure"),
                "Andrew Stanton", "https://placehold.co/300x445?text=Finding+Nemo",
                "A clownfish searches the ocean for his missing son.", 0.0, 8.2));
    }
}
