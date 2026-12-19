package br.com.animeservice.controller;

import br.com.animeservice.dto.AnimeRequestDTO;
import br.com.animeservice.dto.AnimeResponseDTO;
import br.com.animeservice.service.AnimeService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/animes")
public class AnimeController {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public ResponseEntity<Page<AnimeResponseDTO>> findAll(
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(animeService.findAll(pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<AnimeResponseDTO>> search(
            @RequestParam String name,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(animeService.searchByName(name, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimeResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(animeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AnimeResponseDTO> create(@Valid @RequestBody AnimeRequestDTO request) {
        AnimeResponseDTO createdAnime = animeService.create(request);
        URI location = URI.create("/api/animes/" + createdAnime.id());
        return ResponseEntity.created(location).body(createdAnime);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnimeResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody AnimeRequestDTO request) {
        return ResponseEntity.ok(animeService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        animeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
