package tn.esprit.naamaselmi4cce11.service.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.naamaselmi4cce11.domain.Agence;
import tn.esprit.naamaselmi4cce11.domain.CategorieVehicule;
import tn.esprit.naamaselmi4cce11.domain.Equipement;
import tn.esprit.naamaselmi4cce11.domain.StatutVehicule;
import tn.esprit.naamaselmi4cce11.domain.Vehicule;
import tn.esprit.naamaselmi4cce11.exception.ResourceNotFoundException;
import tn.esprit.naamaselmi4cce11.repository.IAgenceRepository;
import tn.esprit.naamaselmi4cce11.repository.IVehiculeRepository;
import tn.esprit.naamaselmi4cce11.service.IEquipementService;
import tn.esprit.naamaselmi4cce11.service.IVehiculeService;
import tn.esprit.naamaselmi4cce11.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeRequestDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeResponseDTO;
import tn.esprit.naamaselmi4cce11.web.dto.VehiculeResumeDTO;
import tn.esprit.naamaselmi4cce11.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementService equipementService;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new IllegalArgumentException("Cette immatriculation existe déjà");
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.agenceId()));
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return toResume(vehiculeRepository.findAll());
    }

    @Override public List<VehiculeResumeDTO> findByMarque(String marque) { return toResume(vehiculeRepository.findByMarque(marque)); }
    @Override public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) { return toResume(vehiculeRepository.findByCategorieAndStatut(categorie, statut)); }
    @Override public List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max) { return toResume(vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max)); }
    @Override public List<VehiculeResumeDTO> findByModele(String motCle) { return toResume(vehiculeRepository.findByModeleContainingIgnoreCase(motCle)); }
    @Override public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) { return toResume(vehiculeRepository.findByCategorieIn(categories)); }
    @Override public boolean existsByImmatriculation(String immatriculation) { return vehiculeRepository.existsByImmatriculation(immatriculation); }
    @Override public long countByStatut(StatutVehicule statut) { return vehiculeRepository.countByStatut(statut); }
    @Override public List<VehiculeResumeDTO> findTroisMoinsChers() { return toResume(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc()); }
    @Override public List<VehiculeResumeDTO> findByAgence(Long agenceId) { return toResume(vehiculeRepository.findByAgenceIdAgence(agenceId)); }
    @Override public List<VehiculeResumeDTO> findSansAgence() { return toResume(vehiculeRepository.findByAgenceIsNull()); }
    @Override public List<VehiculeResumeDTO> findByVilleAgence(String ville) { return toResume(vehiculeRepository.findByVilleAgence(ville)); }
    @Override public List<VehiculeResumeDTO> findByEquipement(String libelle) { return toResume(vehiculeRepository.findByEquipement(libelle)); }
    @Override public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) { return toResume(vehiculeRepository.findAvecAuMoinsNEquipements(n)); }
    @Override public List<VehiculeResumeDTO> findReservesParClient(Long clientId) { return toResume(vehiculeRepository.findReservesParClient(clientId)); }
    @Override public List<VehiculeResumeDTO> findJamaisReserves() { return toResume(vehiculeRepository.findJamaisReserves()); }
    @Override public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) { return toResume(vehiculeRepository.findEnMaintenanceLe(date)); }
    @Override public List<NbVehiculesAgenceDTO> compterParAgence() { return vehiculeRepository.compterParAgence(); }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        Vehicule existant = findEntityById(id);
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        existant.setAgence(vehicule.getAgence());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) throw new ResourceNotFoundException("Véhicule", id);
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule assignToAgence(Long id, Long idAgence) {
        Vehicule vehicule = findEntityById(id);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipment(Long id, Long idEquipment) {
        Vehicule vehicule = findEntityById(id);
        Equipement equipement = equipementService.findById(idEquipment);
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToEquipment(Long id, Long idEquipment) {
        Vehicule vehicule = findEntityById(id);
        Equipement equipement = equipementService.findById(idEquipment);
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    private Vehicule findEntityById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", id));
    }

    private List<VehiculeResumeDTO> toResume(List<Vehicule> vehicules) {
        return vehiculeMapper.toResumeDtoList(vehicules);
    }
}
