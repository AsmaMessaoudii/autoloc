package tn.esprit.asmamessaoudi_4cce10.Service;

import tn.esprit.asmamessaoudi_4cce10.domain.Client;
import tn.esprit.asmamessaoudi_4cce10.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);
    /*List<Reservation> findByClientEmail(String email);
    List<Client> findByDateDebutBetween(LocalDate d1, LocalDate d2);*/

}