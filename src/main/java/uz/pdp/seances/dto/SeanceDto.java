package uz.pdp.seances.dto;

import lombok.*;
import uz.pdp.seances.Hall;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SeanceDto {
    private Date startTime;
    private Hall hall;
    private Integer price;
    private Integer totalSeats;
    private Integer ticketsCount;
}
