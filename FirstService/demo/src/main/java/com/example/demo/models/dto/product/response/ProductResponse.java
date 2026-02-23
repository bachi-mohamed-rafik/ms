package com.example.demo.models.dto.product.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProductResponse(

        @Schema(description = "Lid du produit")
        Long id,

        @Schema(description = "Nom de connexion de l'utilisateur (unique)", example = "jdoe@bna.dz")
        @NotBlank(message = "Le nom de connexion est obligatoire")
        @Size(max = 100, message = "Le nom de connexion ne doit pas dépasser 100 caractères")
        String name,

        @Schema(description = "Prénom de l'utilisateur", example = "Jean")
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères")
        String description,

        @Schema(description = "Nom de famille de l'utilisateur", example = "Dupont")
        @NotBlank(message = "Le nom de famille est obligatoire")
        @Size(max = 50, message = "Le nom de famille ne doit pas dépasser 50 caractères")
        String unitPrice
) {
}
