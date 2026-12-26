package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.exception.ResourceNotFoundException;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe(Long id) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom("Equipe A");
        e.setSpecialite("Backend");
        return e;
    }

    @Test
    void addEquipeSavesAndReturnsEntity() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals(e, equipeService.addEquipe(e));
    }

    @Test
    void updateEquipeSavesAndReturnsEntity() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals(e, equipeService.updateEquipe(e));
    }

    @Test
    void deleteEquipeCallsRepository() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdReturnsEntityWhenFound() {
        Equipe e = equipe(1L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        assertEquals(e, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdThrowsWhenMissing() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipesReturnsList() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(1L), equipe(2L)));
        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntrepriseReturnsList() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe(1L)));
        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntrepriseLinksBoth() {
        Equipe e = equipe(1L);
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertEquals(ent, result.getEntreprise());
    }

    @Test
    void assignEquipeToEntrepriseThrowsWhenEntrepriseMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe(1L)));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> equipeService.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjetAddsProjet() {
        Equipe e = equipe(1L);
        Projet p = new Projet();
        p.setId(7L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.assignEquipeToProjet(1L, 7L);

        assertTrue(result.getProjets().contains(p));
    }

    @Test
    void assignEquipeToProjetThrowsWhenProjetMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe(1L)));
        when(projetRepository.findById(7L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> equipeService.assignEquipeToProjet(1L, 7L));
    }
}
