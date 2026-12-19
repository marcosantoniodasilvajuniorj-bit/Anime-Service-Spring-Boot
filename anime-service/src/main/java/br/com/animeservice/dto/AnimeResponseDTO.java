package br.com.animeservice.dto;

public record AnimeResponseDTO(
        Long id,
        String name,
        String genre,
        Integer releaseYear,
        String studio,
        Integer episodes,
        String synopsis
) {
}
