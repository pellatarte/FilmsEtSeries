package com.basespringboot.controller;

import com.basespringboot.service.GenreService;
import com.basespringboot.dto.GenreDTO;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // READ - Retrieve all genres
    @GetMapping
    public List<GenreDTO> getAll() {
        return genreService.findAll();
    }

    // READ - Retrieve a genre by ID
    @GetMapping("/{id}")
    public GenreDTO getById(@PathVariable Long id) {
        return genreService.findById(id);
    }

    // CREATE - Add a genre
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GenreDTO create(@Valid @RequestBody GenreDTO dto) {
        return genreService.create(dto);
    }

    // UPDATE - Modify a genre
    @PutMapping("/{id}")
    public GenreDTO update(
            @PathVariable Long id,
            @Valid @RequestBody GenreDTO dto) {
        return genreService.update(id, dto);
    }

    // DELETE - Delete a genre
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        genreService.delete(id);
    }
}