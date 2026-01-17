package br.com.alura.adopet.api.dto;

import jakarta.validation.constraints.NotBlank;

public record ReprovacaoAdocaoDTO(
        @NotBlank Long idAdocao,
        @NotBlank String justificativa) {
}
