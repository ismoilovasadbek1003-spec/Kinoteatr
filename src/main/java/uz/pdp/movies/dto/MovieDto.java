package uz.pdp.movies.dto;

import lombok.*;
import uz.pdp.movies.Genre;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MovieDto {
    private String title;
    private Genre genre;
    private Integer durationMinutes;
    private Integer ageLimit;
}
