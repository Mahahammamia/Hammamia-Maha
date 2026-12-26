package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.exception.ResourceNotFoundException;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    private Projet projet(Long id) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet("DevOps");
        return p;
    }

    @Test
    void addProjetSavesAndReturnsEntity() {
        Projet p = projet(1L);
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals(p, projetService.addProjet(p));
    }

    @Test
    void updateProjetSavesAndReturnsEntity() {
        Projet p = projet(1L);
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals(p, projetService.updateProjet(p));
    }

    @Test
    void deleteProjetCallsRepository() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetByIdReturnsEntityWhenFound() {
        Projet p = projet(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        assertEquals(p, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdThrowsWhenMissing() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> projetService.getProjetById(99L));
    }

    @Test
    void getAllProjetsReturnsList() {
        when(projetRepository.findAll()).thenReturn(List.of(projet(1L)));
        assertEquals(1, projetService.getAllProjets().size());
    }
}
