package com.basespringboot.controller;

import com.basespringboot.dto.SerieDTO;
import com.basespringboot.service.SerieService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/series")
public class SerieController {

    private final SerieService serieService;

    public SerieController(SerieService serieService) {
        this.serieService = serieService;
    }

    // READ - Retrieve all series
    @GetMapping
    public List<SerieDTO> getAll() {
        return serieService.getAll();
    }

    // READ - Retrieve a series by ID
    @GetMapping("/{id}")
    public SerieDTO getById(@PathVariable Long id) {
        return serieService.getById(id);
    }

    // CREATE - Add a series
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SerieDTO create(@Valid @RequestBody SerieDTO serieDTO) {
        return serieService.create(serieDTO);
    }

    // UPDATE - Modify a series
    @PutMapping("/{id}")
    public SerieDTO update(
            @PathVariable Long id,
            @Valid @RequestBody SerieDTO serieDTO) {
        return serieService.update(id, serieDTO);
    }

    // DELETE - Delete a series
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        serieService.delete(id);
    }
}