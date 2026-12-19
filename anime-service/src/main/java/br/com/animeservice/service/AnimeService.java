package br.com.animeservice.service;

import br.com.animeservice.dto.AnimeRequestDTO;
import br.com.animeservice.dto.AnimeResponseDTO;
import br.com.animeservice.entity.Anime;
import br.com.animeservice.exception.BusinessException;
import br.com.animeservice.exception.ResourceNotFoundException;
import br.com.animeservice.mapper.AnimeMapper;
import br.com.animeservice.repository.AnimeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AnimeService {

    private final AnimeRepository animeRepository;
    private final AnimeMapper animeMapper;

    public AnimeService(AnimeRepository animeRepository, AnimeMapper animeMapper) {
        this.animeRepository = animeRepository;
        this.animeMapper = animeMapper;
    }

    @Transactional(readOnly = true)
    public Page<AnimeResponseDTO> findAll(Pageable pageable) {
        return animeRepository.findAll(pageable).map(animeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public AnimeResponseDTO findById(Long id) {
        return animeMapper.toResponse(getAnimeOrThrow(id));
    }

    @Transactional(readOnly = true)
    public Page<AnimeResponseDTO> searchByName(String name, Pageable pageable) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("Informe um nome para realizar a busca.");
        }

        return animeRepository.findByNameContainingIgnoreCase(name.trim(), pageable)
                .map(animeMapper::toResponse);
    }

    public AnimeResponseDTO create(AnimeRequestDTO request) {
        if (animeRepository.existsByNameIgnoreCase(request.name().trim())) {
            throw new BusinessException("Já existe um anime cadastrado com esse nome.");
        }

        Anime anime = animeMapper.toEntity(request);
        Anime savedAnime = animeRepository.save(anime);
        return animeMapper.toResponse(savedAnime);
    }

    public AnimeResponseDTO update(Long id, AnimeRequestDTO request) {
        Anime anime = getAnimeOrThrow(id);

        if (animeRepository.existsByNameIgnoreCaseAndIdNot(request.name().trim(), id)) {
            throw new BusinessException("Já existe outro anime cadastrado com esse nome.");
        }

        animeMapper.updateEntity(anime, request);
        Anime updatedAnime = animeRepository.save(anime);
        return animeMapper.toResponse(updatedAnime);
    }

    public void delete(Long id) {
        Anime anime = getAnimeOrThrow(id);
        animeRepository.delete(anime);
    }

    private Anime getAnimeOrThrow(Long id) {
        return animeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Anime não encontrado para o ID: " + id
                ));
    }
}
