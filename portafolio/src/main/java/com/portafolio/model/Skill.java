package com.portafolio.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Luis Alberto Lezama Montalvo
 *         Skill
 */
@Data // Genera los getters y setters
@AllArgsConstructor // genera un constructor para esos datos
@NoArgsConstructor // genera un constructor porque JPA lo necesira
public class Skill {

    private Long id;
    private String name; // Ej: "Java", "HTML", "CSS"
    private Integer levelPercentage; // Ej: 90, 85 (para barras de progreso)
    private String iconClass; // Ej: "fab fa-java" para FontAwesome
    private Long personalInfoId; // Clave foránea a PersonalInfo

}
