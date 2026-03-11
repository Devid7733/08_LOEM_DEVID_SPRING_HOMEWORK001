package org.example.spring_homework001.controller;
import org.apache.commons.lang3.ObjectUtils;
import org.example.spring_homework001.model.Ticket;
import org.example.spring_homework001.model.TicketStatus;
import org.example.spring_homework001.model.dto.request.TicketRequest;
import org.example.spring_homework001.model.dto.response.CustomRespondFail;
import org.example.spring_homework001.model.dto.response.CustomRespondSucess;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


@RestController
@RequestMapping("/api/v1/tickets/")
public class TicketController {

    List<Ticket> tickets = new ArrayList<>();
    private final AtomicInteger atomicInteger = new AtomicInteger(3);

     TicketController(){
        tickets.add(new Ticket(1,"Devid", LocalDate.of(2026,5,12),"Phnom Penh","Washington",1000.25,true, TicketStatus.CANCELLED,"A5" ));
        tickets.add(new Ticket(2,"Sara", LocalDate.of(2027,1,6),"Takeo","Singapore",2000.25,true, TicketStatus.COMPLETED,"B56" ));
     }

    @GetMapping
    public ResponseEntity<?> getAllTickets() {
        CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets retrived successfully","100 OK", tickets ,LocalDateTime.now());
        CustomRespondFail FailRS = new CustomRespondFail(false , "Ticket not found.","404 NOT_FOUND", LocalDateTime.now());
        if (tickets.isEmpty()){
            return ResponseEntity.ok(FailRS);
        }
        return ResponseEntity.ok(SucessRS);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable("id") int ticketId) {

        CustomRespondFail FailRS = new CustomRespondFail(false , "No tickets found with the given ID.","404 NOT_FOUND", LocalDateTime.now());
         for (Ticket ticket : tickets) {
             if (ticket.getTicketId() == (ticketId)) {
                 CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets retrieved successfully","200 OK", ticket ,LocalDateTime.now());
                 return ResponseEntity.ok(SucessRS);
             }
         }
    return ResponseEntity.ok(FailRS);
    }

    @GetMapping("/search-name")
    public ResponseEntity<?> getTicketByName(@RequestParam("name") String PassengerName ){
        CustomRespondFail FailRS = new CustomRespondFail(false , "No tickets found for the given passenger name.","404 NOT_FOUND", LocalDateTime.now());
         for (Ticket ticket : tickets){
            if (ticket.getPassengerName().equals(PassengerName)){
                CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets retrived successfully","200 OK", ticket ,LocalDateTime.now());
                return ResponseEntity.ok(SucessRS);
            }
        }
        return ResponseEntity.ok(FailRS);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> filterByStatusAndDate(@RequestParam TicketStatus ticketstatus, @RequestParam LocalDate date ) {

        CustomRespondFail FailRS = new CustomRespondFail(false, "Data not found.", "404 NOT_FOUND", LocalDateTime.now());
        for (Ticket ticket : tickets) {
            if (ticket.getTicketStatus().equals(ticketstatus) && ticket.getTravelDate().equals(date)) {
                CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Data delete successfully","200 OK", ticket ,LocalDateTime.now());
                return ResponseEntity.ok(SucessRS);
            }
        }
        return ResponseEntity.ok(FailRS);
    }
    @PostMapping("/create-ticket")
    public ResponseEntity<?> createTicket(@RequestBody TicketRequest request){
        CustomRespondFail FailRS = new CustomRespondFail(false , "Ticket is fail to created.","400 Bad Request", LocalDateTime.now());
         Ticket ticket = new Ticket(
                 atomicInteger.getAndIncrement(),
                 request.getPassengerName(),
                 request.getTravelDate(),
                 request.getSourceStation(),
                 request.getDestinationStation(),
                 request.getPrice(),
                 request.getPaymentStatus(),
                 request.getTicketStatus(),
                 request.getSeatNumber()
                 );
         if (ObjectUtils.isEmpty(ticket)){
             return ResponseEntity.ok(FailRS);
         }
         tickets.add(ticket);
        CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets created successfully","200 OK", ticket ,LocalDateTime.now());
         return ResponseEntity.ok(SucessRS);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateTicketById(@PathVariable("id") int ticketID, @RequestBody TicketRequest request){
        CustomRespondFail FailRS = new CustomRespondFail(false , "Ticket is fail to Update.","404 NOT_FOUND", LocalDateTime.now());
         for (Ticket ticket : tickets){
        if (ticket.getTicketId()==ticketID){
            CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets updated successfully","200 OK", ticket ,LocalDateTime.now());
        ticket.setPassengerName(request.getPassengerName());
        ticket.setTicketStatus(request.getTicketStatus());
        ticket.setDestinationStation(request.getDestinationStation());
        ticket.setPrice(request.getPrice());
        ticket.setSeatNumber(request.getSeatNumber());
        ticket.setSourceStation(request.getSourceStation());
        ticket.setPaymentStatus(request.getPaymentStatus());
        ticket.setTravelDate(request.getTravelDate());
        return ResponseEntity.ok(SucessRS);
        }
    }
         return ResponseEntity.ok(FailRS);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTicketById(@PathVariable("id") int ticketId){
        CustomRespondFail FailRS = new CustomRespondFail(false , "Ticket not found.","404 NOT_FOUND", LocalDateTime.now());
         for (Ticket ticket : tickets){
             if (ticket.getTicketId() == ticketId){
                 CustomRespondSucess SucessRS = new CustomRespondSucess(true , "Tickets delete successfully","200 OK", ticket ,LocalDateTime.now());
                 tickets.remove(ticket);
                 return ResponseEntity.ok(SucessRS);
             }
         }
        return ResponseEntity.ok(FailRS);
    }




}
