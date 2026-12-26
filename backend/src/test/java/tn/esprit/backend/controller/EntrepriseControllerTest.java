package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController controller;

    private Entreprise entreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntrepriseReturnsDto() {
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(entreprise());
        EntrepriseDTO result = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));
        assertEquals(1L, result.id());
        assertEquals("Esprit", result.nom());
    }

    @Test
    void updateEntrepriseReturnsDto() {
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(entreprise());
        EntrepriseDTO result = controller.updateEntreprise(new EntrepriseDTO(1L, "Esprit", "Tunis"));
        assertEquals("Tunis", result.adresse());
    }

    @Test
    void deleteEntrepriseDelegatesToService() {
        controller.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseByIdReturnsDto() {
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise());
        assertEquals("Esprit", controller.getEntrepriseById(1L).nom());
    }

    @Test
    void getAllEntreprisesReturnsDtos() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
