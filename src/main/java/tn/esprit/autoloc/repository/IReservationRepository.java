package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.Entity.Reservation;

import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Afficher les réservations effectuées par un client
    List<Reservation> findByClient_IdClient(Long idClient);

    // Compter le nombre de réservations effectuées par chaque client
    @Query("SELECT r.client.nom, r.client.prenom, COUNT(r) FROM Reservation r GROUP BY r.client.nom, r.client.prenom")
    List<Object[]> countReservationsByClient();
}
