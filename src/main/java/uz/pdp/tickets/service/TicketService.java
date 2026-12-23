package uz.pdp.tickets.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import uz.pdp.seances.exceptions.SeanceFullException;
import uz.pdp.tickets.dto.TicketDto;

@Service
public class TicketService {

    private final JdbcTemplate jdbcTemplate;

    public TicketService(@Qualifier("ticketJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public void save(TicketDto ticketDto) {
        var sql1 = "insert into tickets(customer_name, phone, quantity) values ( ?, ?, ?)";
        jdbcTemplate.update(sql1,
                ticketDto.getCustomerName(),
                ticketDto.getPhone(),
                ticketDto.getQuantity()
        );
        var sql2 =
                "update seances set tickets_count = tickets_count + 1 where id = ? and tickets_count < total_seats";
        int updated = jdbcTemplate.update(sql2);
        if (updated == 0) {
            throw new SeanceFullException("Seansda bo'sh joy yo'q");
        }
    }


}
