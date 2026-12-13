package tn.unishop.api.dto;

import java.math.BigDecimal;

// DTO renvoye au client de l'API
public record CommandeReponse(Integer commandeId, String client, String statut, BigDecimal montantTotal) { }
