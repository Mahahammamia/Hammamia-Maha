package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class DtoMapperTest {

    @Test
    void nullEntitiesGiveNullDtos() {
        assertNull(DtoMapper.toDto((Entreprise) null));
        assertNull(DtoMapper.toDto((Projet) null));
        assertNull(DtoMapper.toDto((Equipe) null));
        assertNull(DtoMapper.toDto((ProjetDetaille) null));
    }

    @Test
    void entrepriseRoundTrip() {
        Entreprise e = DtoMapper.toEntity(new EntrepriseDTO(1L, "Esprit", "Tunis"));
        assertEquals(new EntrepriseDTO(1L, "Esprit", "Tunis"), DtoMapper.toDto(e));
    }

    @Test
    void projetRoundTrip() {
        Projet p = DtoMapper.toEntity(new ProjetDTO(2L, "DevOps"));
        assertEquals(new ProjetDTO(2L, "DevOps"), DtoMapper.toDto(p));
    }

    @Test
    void equipeWithEntrepriseKeepsEntrepriseId() {
        EquipeDTO dto = new EquipeDTO(3L, "Equipe A", "Backend", new EntrepriseDTO(5L, "Esprit", "Tunis"));
        Equipe e = DtoMapper.toEntity(dto);
        assertEquals(5L, e.getEntreprise().getId());
        assertEquals(dto, DtoMapper.toDto(e));
    }

    @Test
    void equipeWithoutEntrepriseHasNoEntreprise() {
        Equipe e = DtoMapper.toEntity(new EquipeDTO(3L, "Equipe A", "Backend", null));
        assertNull(e.getEntreprise());
        assertNull(DtoMapper.toDto(e).entreprise());
    }

    @Test
    void equipeWithEmptyEntrepriseHasNoEntreprise() {
        Equipe e = DtoMapper.toEntity(new EquipeDTO(3L, "Equipe A", "Backend", new EntrepriseDTO(null, null, null)));
        assertNull(e.getEntreprise());
    }

    @Test
    void projetDetailleRoundTrip() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(4L, "Desc", "Docker", 99.5, LocalDate.of(2026, 1, 15));
        assertEquals(dto, DtoMapper.toDto(DtoMapper.toEntity(dto)));
    }
}
