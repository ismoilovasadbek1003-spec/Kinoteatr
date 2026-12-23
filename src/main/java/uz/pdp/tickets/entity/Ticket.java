package uz.pdp.tickets.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Ticket {
    private Integer id;
    private Integer seanceId;
    private String customerName;
    private String phone;
    private Integer quantity;
}
