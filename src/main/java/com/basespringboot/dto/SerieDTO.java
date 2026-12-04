package com.basespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SerieDTO {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    private String title;

    @Min(value = 1, message = "Il faut au minimum une saison")
    private int seasons;

    @Min(value = 1888, message = "L'année de sortie est invalide")
    private int releaseYear;

    @NotNull(message = "Le genre est obligatoire")
    private Long genreId;

    private String genreName;

}