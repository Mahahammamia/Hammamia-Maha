package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController controller;

    private Equipe equipe() {
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        ent.setNom("Esprit");
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("Equipe A");
        e.setSpecialite("Backend");
        e.setEntreprise(ent);
        return e;
    }

    @Test
    void addEquipeReturnsDtoWithEntreprise() {
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(equipe());
        EquipeDTO dto = new EquipeDTO(null, "Equipe A", "Backend", new EntrepriseDTO(5L, null, null));
        EquipeDTO result = controller.addEquipe(dto);
        assertEquals(5L, result.entreprise().id());
    }

    @Test
    void updateEquipeReturnsDto() {
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(equipe());
        EquipeDTO result = controller.updateEquipe(new EquipeDTO(1L, "Equipe A", "Backend", null));
        assertEquals("Equipe A", result.nom());
    }

    @Test
    void deleteEquipeDelegatesToService() {
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeByIdReturnsDto() {
        when(equipeService.getEquipeById(1L)).thenReturn(equipe());
        assertEquals("Backend", controller.getEquipeById(1L).specialite());
    }

    @Test
    void getAllEquipesReturnsDtos() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntrepriseReturnsDtos() {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(equipe(), equipe()));
        assertEquals(2, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntrepriseReturnsDto() {
        when(equipeService.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe());
        assertEquals(5L, controller.assignEquipeToEntreprise(1L, 5L).entreprise().id());
    }

    @Test
    void assignEquipeToProjetReturnsDto() {
        when(equipeService.assignEquipeToProjet(1L, 7L)).thenReturn(equipe());
        assertEquals(1L, controller.assignEquipeToProjet(1L, 7L).id());
    }
}
