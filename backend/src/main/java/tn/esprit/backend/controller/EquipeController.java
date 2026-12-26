package tn.esprit.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.mapper.DtoMapper;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@RequiredArgsConstructor
public class EquipeController {

    private final IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipe) {
        return DtoMapper.toDto(equipeService.addEquipe(DtoMapper.toEntity(equipe)));
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO equipe) {
        return DtoMapper.toDto(equipeService.updateEquipe(DtoMapper.toEntity(equipe)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return DtoMapper.toDto(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes().stream().map(DtoMapper::toDto).toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream().map(DtoMapper::toDto).toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return DtoMapper.toDto(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return DtoMapper.toDto(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}
