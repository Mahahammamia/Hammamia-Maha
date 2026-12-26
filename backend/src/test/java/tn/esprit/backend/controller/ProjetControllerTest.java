package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController controller;

    private Projet projet() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("DevOps");
        return p;
    }

    @Test
    void addProjetReturnsDto() {
        when(projetService.addProjet(any(Projet.class))).thenReturn(projet());
        ProjetDTO result = controller.addProjet(new ProjetDTO(null, "DevOps"));
        assertEquals(1L, result.id());
    }

    @Test
    void updateProjetReturnsDto() {
        when(projetService.updateProjet(any(Projet.class))).thenReturn(projet());
        assertEquals("DevOps", controller.updateProjet(new ProjetDTO(1L, "DevOps")).sujet());
    }

    @Test
    void deleteProjetDelegatesToService() {
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetByIdReturnsDto() {
        when(projetService.getProjetById(1L)).thenReturn(projet());
        assertEquals("DevOps", controller.getProjetById(1L).sujet());
    }

    @Test
    void getAllProjetsReturnsDtos() {
        when(projetService.getAllProjets()).thenReturn(List.of(projet(), projet()));
        assertEquals(2, controller.getAllProjets().size());
    }
}
