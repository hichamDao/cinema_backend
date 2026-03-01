package org.sid.cinema.web;

import lombok.Data;
import org.sid.cinema.Entities.Film;
import org.sid.cinema.Entities.Ticket;
import org.sid.cinema.dao.FilmRepository;
import org.sid.cinema.dao.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin("*")
public class CinemaRestController {

    @Autowired
    private FilmRepository filmRepository;
    @Autowired
    private TicketRepository ticketRepository;

    @GetMapping(path = "/imageFilm/{id}", produces = MediaType.IMAGE_JPEG_VALUE)
    public byte[] imagesFilm(@PathVariable(name = "id") Long id) throws Exception {
        Film f = filmRepository.findById(id).get();
        String nomPhoto = f.getPhoto();
        File file = new File(System.getProperty("user.home") + "G://Backup//cinema//images/" + nomPhoto + ".jpg");
        Path path = Paths.get(file.toURI());
        return Files.readAllBytes(path);

    }

    @PostMapping("/payerTickets")
    @Transactional
    public List<Ticket> payerTickets(@RequestBody TicketForm ticketForm){
        List<Ticket> listTickets=new ArrayList<>();
        ticketForm.getTickets().forEach(idTicket -> {
                    Ticket ticket = ticketRepository.findById(idTicket).get();
                    ticket.setReserve(true);
                    ticket.setCodePayement(ticketForm.getCodePayement());
                    ticket.setNomClient(ticketForm.getNomClient());
                    ticketRepository.save(ticket);
                    listTickets.add(ticket) ;
                });
                return listTickets;
    }


}

@Data
class TicketForm {
    private String NomClient;
    private int codePayement;
    private List<Long> tickets = new ArrayList<>();
}
