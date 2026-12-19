package br.com.animeservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AnimeRequestDTO(
        @NotBlank(message = "O nome do anime é obrigatório.")
        @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres.")
        String name,

        @NotBlank(message = "O gênero é obrigatório.")
        @Size(max = 80, message = "O gênero deve ter no máximo 80 caracteres.")
        String genre,

        @NotNull(message = "O ano de lançamento é obrigatório.")
        @Min(value = 1900, message = "O ano de lançamento deve ser maior ou igual a 1900.")
        @Max(value = 2100, message = "O ano de lançamento deve ser menor ou igual a 2100.")
        Integer releaseYear,

        @NotBlank(message = "O estúdio é obrigatório.")
        @Size(max = 120, message = "O estúdio deve ter no máximo 120 caracteres.")
        String studio,

        @NotNull(message = "A quantidade de episódios é obrigatória.")
        @Min(value = 1, message = "O anime deve ter pelo menos 1 episódio.")
        @Max(value = 10000, message = "A quantidade de episódios deve ser menor ou igual a 10000.")
        Integer episodes,

        @Size(max = 1000, message = "A sinopse deve ter no máximo 1000 caracteres.")
        String synopsis
) {
}
