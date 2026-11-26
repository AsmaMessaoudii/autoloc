package tn.esprit.asmamessaoudi_4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.asmamessaoudi_4cce10.domain.Client;
import tn.esprit.asmamessaoudi_4cce10.domain.Reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IClientRepository extends JpaRepository<Client, Long> {
    @Query("select client from Client client join client.reservations res where res.dateDebut between :debut and :fin")
    List<Client> findByReservations(LocalDate debut, LocalDate fin);
}