package tn.esprit.naamaselmi4cce11.service;

import tn.esprit.naamaselmi4cce11.domain.CategorieVehicule;
import tn.esprit.naamaselmi4cce11.domain.StatutVehicule;
import tn.esprit.naamaselmi4cce11.domain.Vehicule;
import tn.esprit.naamaselmi4cce11.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeRequestDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeResponseDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModele(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();

    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule assignToAgence(Long id, Long idAgence);
    Vehicule assignToEquipment(Long id, Long idEquipment);
    Vehicule unassignToEquipment(Long id, Long idEquipment);
    Vehicule addAndAssignToAgence(Vehicule vehicule, Long idAgence);
}
