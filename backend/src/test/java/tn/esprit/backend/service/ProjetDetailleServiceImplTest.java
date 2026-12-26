package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.exception.ResourceNotFoundException;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille detail(Long id) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(id);
        d.setDescription("Pipeline CI/CD");
        d.setTechnologie("Jenkins");
        return d;
    }

    @Test
    void addProjetDetailleSavesAndReturnsEntity() {
        ProjetDetaille d = detail(1L);
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertEquals(d, projetDetailleService.addProjetDetaille(d));
    }

    @Test
    void updateProjetDetailleSavesAndReturnsEntity() {
        ProjetDetaille d = detail(1L);
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertEquals(d, projetDetailleService.updateProjetDetaille(d));
    }

    @Test
    void deleteProjetDetailleCallsRepository() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleByIdReturnsEntityWhenFound() {
        ProjetDetaille d = detail(1L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        assertEquals(d, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdThrowsWhenMissing() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetaillesReturnsList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(detail(1L)));
        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjetReturnsList() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(detail(1L), detail(2L)));
        assertEquals(2, projetDetailleService.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assignProjetDetailleToProjetLinksBoth() {
        ProjetDetaille d = detail(1L);
        Projet p = new Projet();
        p.setId(3L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 3L);

        assertEquals(p, result.getProjet());
    }

    @Test
    void assignProjetDetailleToProjetThrowsWhenProjetMissing() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail(1L)));
        when(projetRepository.findById(3L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,
                () -> projetDetailleService.assignProjetDetailleToProjet(1L, 3L));
    }
}
