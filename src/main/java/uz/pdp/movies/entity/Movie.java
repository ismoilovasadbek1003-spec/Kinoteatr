package uz.pdp.movies.entity;

import lombok.*;
import uz.pdp.movies.Genre;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Movie {
    private Integer id;
    private String title;
    private Genre genre;
    private Integer durationMinutes;
    private Integer ageLimit;
    private String poster;
}
