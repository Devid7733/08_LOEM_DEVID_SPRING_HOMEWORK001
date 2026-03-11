package org.example.spring_homework001.model.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.spring_homework001.model.TicketStatus;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TicketRequest {
    private String passengerName;
    private LocalDate travelDate;
    private String sourceStation;
    private String destinationStation;
    private double price;
    private Boolean paymentStatus;
    private TicketStatus ticketStatus;
    private String seatNumber;
}
