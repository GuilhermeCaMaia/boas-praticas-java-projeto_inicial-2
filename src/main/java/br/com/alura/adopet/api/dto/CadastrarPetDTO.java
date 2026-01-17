package br.com.alura.adopet.api.dto;

import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.TipoPet;
import jakarta.validation.constraints.NotNull;

public record CadastrarPetDTO(
        @NotNull TipoPet tipo,
        @NotNull String nome,
        @NotNull String raca,
        @NotNull int idade,
        @NotNull String cor,
        @NotNull Float peso,
        @NotNull Long abrigo_id
) {
}
