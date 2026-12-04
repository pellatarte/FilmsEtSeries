package com.basespringboot.service;

import com.basespringboot.dto.SerieDTO;
import com.basespringboot.entity.Genre;
import com.basespringboot.entity.Serie;
import com.basespringboot.repository.GenreRepository;
import com.basespringboot.repository.SerieRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SerieServiceImpl implements SerieService {

    private final SerieRepository serieRepository;
    private final GenreRepository genreRepository;

    public SerieServiceImpl(
            SerieRepository serieRepository,
            GenreRepository genreRepository) {
        this.serieRepository = serieRepository;
        this.genreRepository = genreRepository;
    }

    // READ - Retrieve all series
    @Override
    public List<SerieDTO> getAll() {
        return serieRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // READ - Retrieve a series by ID
    @Override
    public SerieDTO getById(Long id) {
        return toDTO(findSerieOrThrow(id));
    }

    // CREATE - Add a series
    @Override
    public SerieDTO create(SerieDTO dto) {
        Serie serie = new Serie();
        applyDto(serie, dto);
        return toDTO(serieRepository.save(serie));
    }

    // UPDATE - Modify a series
    @Override
    public SerieDTO update(Long id, SerieDTO dto) {
        Serie serie = findSerieOrThrow(id);
        applyDto(serie, dto);
        return toDTO(serieRepository.save(serie));
    }

    // DELETE - Delete a series
    @Override
    public void delete(Long id) {
        if (!serieRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Série introuvable : " + id);
        }

        serieRepository.deleteById(id);
    }

    // Check whether the series exists
    private Serie findSerieOrThrow(Long id) {
        return serieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Série introuvable : " + id));
    }

    // Copy the DTO data to the entity
    private void applyDto(Serie serie, SerieDTO dto) {

        serie.setTitle(dto.getTitle());
        serie.setSeasons(dto.getSeasons());
        serie.setReleaseYear(dto.getReleaseYear());

        if (dto.getGenreId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Un genre est obligatoire");
        }

        Genre genre = genreRepository.findById(dto.getGenreId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Genre introuvable : " + dto.getGenreId()));

        serie.setGenre(genre);
    }

    // Convert an entity to a DTO
    private SerieDTO toDTO(Serie serie) {

        SerieDTO dto = new SerieDTO();

        dto.setId(serie.getId());
        dto.setTitle(serie.getTitle());
        dto.setSeasons(serie.getSeasons());
        dto.setReleaseYear(serie.getReleaseYear());

        if (serie.getGenre() != null) {
            dto.setGenreId(serie.getGenre().getId());
            dto.setGenreName(serie.getGenre().getName());
        }

        return dto;
    }
}