package com.portafolio.model;

/**
 * @author Luis Alberto Lezama Montalvo
 * Education
 */

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Education {
    private Long id;
    private String degree; // ejempl: Ingenieria en Sistemas Computacionales
    private String institution;
    private LocalDate startDate;
    private LocalDate endDate; // puede ser null si esta en curso
    private String description;
    private Long personalInfoId; // llave foranea a PeronalInfo.java

}
