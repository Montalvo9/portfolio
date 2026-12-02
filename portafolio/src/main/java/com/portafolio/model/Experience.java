package com.portafolio.model;

import java.time.LocalDate;

public class Experience {
    private Long id;
    private String jobTitle; // Ej: "Full Stack Developer"
    private String companyName;
    private LocalDate startDate;
    private LocalDate endDate; // Puede ser null si es el puesto actual
    private String description; // Responsabilidades y logros
    private Long personalInfoId; // Clave foránea a PersonalInfo

}
