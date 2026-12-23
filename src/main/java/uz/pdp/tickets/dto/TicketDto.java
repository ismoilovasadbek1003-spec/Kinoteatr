package uz.pdp.tickets.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class TicketDto {
    private String customerName;
    private String phone;
    private Integer quantity;
}
