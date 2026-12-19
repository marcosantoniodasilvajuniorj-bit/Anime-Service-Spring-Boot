package br.com.animeservice.mapper;

import br.com.animeservice.dto.AnimeRequestDTO;
import br.com.animeservice.dto.AnimeResponseDTO;
import br.com.animeservice.entity.Anime;
import org.springframework.stereotype.Component;

@Component
public class AnimeMapper {

    public Anime toEntity(AnimeRequestDTO request) {
        Anime anime = new Anime();
        updateEntity(anime, request);
        return anime;
    }

    public void updateEntity(Anime anime, AnimeRequestDTO request) {
        anime.setName(request.name().trim());
        anime.setGenre(request.genre().trim());
        anime.setReleaseYear(request.releaseYear());
        anime.setStudio(request.studio().trim());
        anime.setEpisodes(request.episodes());
        anime.setSynopsis(request.synopsis() == null ? null : request.synopsis().trim());
    }

    public AnimeResponseDTO toResponse(Anime anime) {
        return new AnimeResponseDTO(
                anime.getId(),
                anime.getName(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getStudio(),
                anime.getEpisodes(),
                anime.getSynopsis()
        );
    }
}
