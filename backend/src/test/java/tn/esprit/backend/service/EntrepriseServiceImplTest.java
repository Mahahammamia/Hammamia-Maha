package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.exception.ResourceNotFoundException;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise(Long id) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntrepriseSavesAndReturnsEntity() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals(e, entrepriseService.addEntreprise(e));
    }

    @Test
    void updateEntrepriseSavesAndReturnsEntity() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals(e, entrepriseService.updateEntreprise(e));
    }

    @Test
    void deleteEntrepriseCallsRepository() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdReturnsEntityWhenFound() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        assertEquals(e, entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdThrowsWhenMissing() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprisesReturnsList() {
        List<Entreprise> list = List.of(entreprise(1L), entreprise(2L));
        when(entrepriseRepository.findAll()).thenReturn(list);
        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }
}
