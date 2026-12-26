package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

/**
 * Conversion entre les entites JPA et les DTO exposes par l'API REST.
 * Les entites ne sont jamais recues directement depuis une requete HTTP.
 */
public final class DtoMapper {

    private DtoMapper() {
    }

    public static EntrepriseDTO toDto(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }
        return new EntrepriseDTO(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }

    public static Entreprise toEntity(EntrepriseDTO dto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(dto.id());
        entreprise.setNom(dto.nom());
        entreprise.setAdresse(dto.adresse());
        return entreprise;
    }

    public static ProjetDTO toDto(Projet projet) {
        if (projet == null) {
            return null;
        }
        return new ProjetDTO(projet.getId(), projet.getSujet());
    }

    public static Projet toEntity(ProjetDTO dto) {
        Projet projet = new Projet();
        projet.setId(dto.id());
        projet.setSujet(dto.sujet());
        return projet;
    }

    public static EquipeDTO toDto(Equipe equipe) {
        if (equipe == null) {
            return null;
        }
        return new EquipeDTO(equipe.getId(), equipe.getNom(), equipe.getSpecialite(),
                toDto(equipe.getEntreprise()));
    }

    public static Equipe toEntity(EquipeDTO dto) {
        Equipe equipe = new Equipe();
        equipe.setId(dto.id());
        equipe.setNom(dto.nom());
        equipe.setSpecialite(dto.specialite());
        if (dto.entreprise() != null && dto.entreprise().id() != null) {
            equipe.setEntreprise(toEntity(dto.entreprise()));
        }
        return equipe;
    }

    public static ProjetDetailleDTO toDto(ProjetDetaille projetDetaille) {
        if (projetDetaille == null) {
            return null;
        }
        return new ProjetDetailleDTO(projetDetaille.getId(), projetDetaille.getDescription(),
                projetDetaille.getTechnologie(), projetDetaille.getCoutProvisoire(),
                projetDetaille.getDateDebut());
    }

    public static ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(dto.id());
        projetDetaille.setDescription(dto.description());
        projetDetaille.setTechnologie(dto.technologie());
        projetDetaille.setCoutProvisoire(dto.coutProvisoire());
        projetDetaille.setDateDebut(dto.dateDebut());
        return projetDetaille;
    }
}
