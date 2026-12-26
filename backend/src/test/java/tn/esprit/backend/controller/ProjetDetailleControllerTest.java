package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController controller;

    private ProjetDetaille detail() {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(1L);
        d.setDescription("Pipeline CI/CD");
        d.setTechnologie("Jenkins");
        d.setCoutProvisoire(1500.0);
        d.setDateDebut(LocalDate.of(2026, 12, 1));
        return d;
    }

    private ProjetDetailleDTO dto() {
        return new ProjetDetailleDTO(null, "Pipeline CI/CD", "Jenkins", 1500.0, LocalDate.of(2026, 12, 1));
    }

    @Test
    void addProjetDetailleReturnsDto() {
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail());
        assertEquals("Jenkins", controller.addProjetDetaille(dto()).technologie());
    }

    @Test
    void updateProjetDetailleReturnsDto() {
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail());
        assertEquals(1500.0, controller.updateProjetDetaille(dto()).coutProvisoire());
    }

    @Test
    void deleteProjetDetailleDelegatesToService() {
        controller.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleByIdReturnsDto() {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(detail());
        assertEquals(LocalDate.of(2026, 12, 1), controller.getProjetDetailleById(1L).dateDebut());
    }

    @Test
    void getAllProjetsDetaillesReturnsDtos() {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(detail()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjetReturnsDtos() {
        when(projetDetailleService.getProjetDetaillesByProjet(3L)).thenReturn(List.of(detail(), detail()));
        assertEquals(2, controller.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assignProjetDetailleToProjetReturnsDto() {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 3L)).thenReturn(detail());
        assertEquals("Pipeline CI/CD", controller.assignProjetDetailleToProjet(1L, 3L).description());
    }
}
