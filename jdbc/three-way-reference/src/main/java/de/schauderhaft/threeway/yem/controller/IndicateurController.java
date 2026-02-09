package de.schauderhaft.threeway.yem.controller;

import de.schauderhaft.threeway.yem.Indicateur;
import de.schauderhaft.threeway.yem.IndicateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/indicateurs")
public class IndicateurController {

    private final IndicateurRepository indicateurRepository;

    public IndicateurController(IndicateurRepository indicateurRepository) {
        this.indicateurRepository = indicateurRepository;
    }

    @GetMapping
    public Iterable<Indicateur> getAllIndicateurs() {
        return indicateurRepository.findAll();
    }

    @GetMapping("/{id}")
    public Indicateur getIndicateur(@PathVariable Long id) {
        return indicateurRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Indicateur not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Indicateur createIndicateur(@RequestBody Indicateur indicateur) {
        return indicateurRepository.save(indicateur);
    }

    @PutMapping("/{id}")
    public Indicateur updateIndicateur(@PathVariable Long id, @RequestBody Indicateur indicateur) {
        if (!indicateurRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Indicateur not found");
        }
        return indicateurRepository.save(indicateur);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIndicateur(@PathVariable Long id) {
        if (!indicateurRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Indicateur not found");
        }
        indicateurRepository.deleteById(id);
    }
}
