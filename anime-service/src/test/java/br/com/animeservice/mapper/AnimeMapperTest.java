package br.com.animeservice.mapper;

import br.com.animeservice.dto.AnimeRequestDTO;
import br.com.animeservice.dto.AnimeResponseDTO;
import br.com.animeservice.entity.Anime;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AnimeMapperTest {

    private final AnimeMapper mapper = new AnimeMapper();

    @Test
    void shouldConvertRequestDtoToEntity() {
        AnimeRequestDTO request = new AnimeRequestDTO(
                "  Fullmetal Alchemist  ", "  Aventura  ", 2003,
                "Bones", 51, "Dois irmãos procuram a pedra filosofal.");

        Anime anime = mapper.toEntity(request);

        assertEquals("Fullmetal Alchemist", anime.getName());
        assertEquals("Aventura", anime.getGenre());
        assertEquals(2003, anime.getReleaseYear());
        assertEquals("Bones", anime.getStudio());
        assertEquals(51, anime.getEpisodes());
    }

    @Test
    void shouldConvertEntityToResponseDto() {
        Anime anime = new Anime(7L, "Cowboy Bebop", "Ficção científica",
                1998, "Sunrise", 26, "Uma equipe viaja pelo espaço.");

        AnimeResponseDTO response = mapper.toResponse(anime);

        assertEquals(7L, response.id());
        assertEquals("Cowboy Bebop", response.name());
        assertEquals("Sunrise", response.studio());
    }
}
