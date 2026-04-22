package tn.fsegt.foyer.DTO;

import lombok.*;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoyerDTO {
    private long idFoyer;
    private String nomFoyer;
    private long capaciteFoyer;
    private String nomUniversite;
}
 