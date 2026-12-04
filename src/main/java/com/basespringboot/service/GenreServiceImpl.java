package com.basespringboot.service;

import com.basespringboot.dto.GenreDTO;
import com.basespringboot.entity.Genre;
import com.basespringboot.repository.GenreRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    public GenreServiceImpl(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    // READ - Retrieve all genres
    @Override
    public List<GenreDTO> findAll() {
        return genreRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    // READ - Retrieve a genre by ID
    @Override
    public GenreDTO findById(Long id) {
        return toDto(getGenreOrThrow(id));
    }

    // CREATE - Add a genre
    @Override
    public GenreDTO create(GenreDTO dto) {
        Genre genre = toEntity(dto);
        Genre saved = genreRepository.save(genre);
        return toDto(saved);
    }

    // UPDATE - Modify a genre
    @Override
    public GenreDTO update(Long id, GenreDTO dto) {
        Genre genre = getGenreOrThrow(id);

        genre.setName(dto.name());
        genre.setDescription(dto.description());

        Genre saved = genreRepository.save(genre);
        return toDto(saved);
    }

    // DELETE - Delete a genre
    @Override
    public void delete(Long id) {
        Genre genre = getGenreOrThrow(id);

        if (!genre.getSeries().isEmpty()
                || !genre.getFilms().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer ce genre : des films ou des séries y sont liés"
            );
        }

        genreRepository.delete(genre);
    }

    // Convert an entity to a DTO
    private GenreDTO toDto(Genre genre) {
        return new GenreDTO(
                genre.getId(),
                genre.getName(),
                genre.getDescription()
        );
    }

    // Convert a DTO to an entity
    private Genre toEntity(GenreDTO dto) {
        Genre genre = new Genre();

        genre.setName(dto.name());
        genre.setDescription(dto.description());

        return genre;
    }

    // Check whether the genre exists
    private Genre getGenreOrThrow(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Genre introuvable avec l'id " + id
                ));
    }
}