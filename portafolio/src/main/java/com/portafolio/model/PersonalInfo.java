package com.portafolio.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Los modelos o models nos referimos a las entidades (clases que representan
 * las tablas de la base de datos)
 */
@Data // genera los setters y getters
@AllArgsConstructor
@NoArgsConstructor // genera un constructor sin argumentos
public class PersonalInfo {
    private Long id; // clave primaria
    private String firstName;
    private String lastName;
    private String title; // Ejemplo "Full Stack developer"
    private String profileDescription; // Texton largo de : Who am I?
    private String profileImageUrl; // URL o la ruta del perfil;
    private Integer yearsOfExperience;
    private String email;
    private String phone;
    private String linkedinUr;
    private String githubUrl;

}
