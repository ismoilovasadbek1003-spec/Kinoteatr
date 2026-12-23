package uz.pdp.seances.entity;

import lombok.*;
import uz.pdp.seances.Hall;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Seance {
    private Integer id;
    private Integer movieId;
    private Date startTime;
    private Hall hall;
    private Integer price;
    private Integer totalSeats;
    private Integer ticketsCount;

}
