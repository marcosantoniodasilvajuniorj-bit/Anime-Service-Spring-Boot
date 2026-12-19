package br.com.animeservice.service;

import br.com.animeservice.dto.AnimeRequestDTO;
import br.com.animeservice.dto.AnimeResponseDTO;
import br.com.animeservice.entity.Anime;
import br.com.animeservice.exception.BusinessException;
import br.com.animeservice.exception.ResourceNotFoundException;
import br.com.animeservice.mapper.AnimeMapper;
import br.com.animeservice.repository.AnimeRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnimeServiceTest {

    @Mock
    private AnimeRepository animeRepository;

    private AnimeService animeService;

    @BeforeEach
    void setUp() {
        animeService = new AnimeService(animeRepository, new AnimeMapper());
    }

    @Test
    void shouldCreateAnime() {
        AnimeRequestDTO request = new AnimeRequestDTO(
                "Naruto", "Aventura", 2002, "Pierrot", 220, "Um jovem ninja.");
        Anime savedAnime = new Anime(1L, "Naruto", "Aventura", 2002,
                "Pierrot", 220, "Um jovem ninja.");

        when(animeRepository.existsByNameIgnoreCase("Naruto")).thenReturn(false);
        when(animeRepository.save(any(Anime.class))).thenReturn(savedAnime);

        AnimeResponseDTO response = animeService.create(request);

        assertEquals(1L, response.id());
        assertEquals("Naruto", response.name());
        verify(animeRepository).save(any(Anime.class));
    }

    @Test
    void shouldRejectAnimeWithDuplicateName() {
        AnimeRequestDTO request = new AnimeRequestDTO(
                "Naruto", "Aventura", 2002, "Pierrot", 220, null);
        when(animeRepository.existsByNameIgnoreCase("Naruto")).thenReturn(true);

        assertThrows(BusinessException.class, () -> animeService.create(request));
    }

    @Test
    void shouldReturnNotFoundWhenAnimeDoesNotExist() {
        when(animeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> animeService.findById(99L));
    }
}
