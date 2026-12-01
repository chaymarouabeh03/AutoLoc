package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.Entity.Vehicule;

import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Afficher les véhicules appartenant à une agence donnée
    List<Vehicule> findByAgence_IdAgence(Long idAgence);

    // Compter le nombre de véhicules de chaque agence
    @Query("SELECT v.agence.nom, COUNT(v) FROM Vehicule v GROUP BY v.agence.nom")
    List<Object[]> countVehiculesByAgence();
}
