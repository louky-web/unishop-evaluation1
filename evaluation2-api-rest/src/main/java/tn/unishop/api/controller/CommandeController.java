package tn.unishop.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.unishop.api.dto.*;
import tn.unishop.api.service.CommandeService;

// CONTROLEUR REST des commandes
@RestController
@RequestMapping("/api/commandes")
public class CommandeController {
    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    // POST /api/commandes : repond 201 (cree)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeReponse commander(@Valid @RequestBody CommandeRequete requete) {
        return service.commander(requete);
    }
}
