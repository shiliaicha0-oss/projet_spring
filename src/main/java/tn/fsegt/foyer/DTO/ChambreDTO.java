package tn.fsegt.foyer.DTO;

import lombok.*;
import tn.fsegt.foyer.entities.TypeChambre;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChambreDTO {

    private Long idChambre;
    private Long numeroChambre;
    private TypeChambre typeChambre; // nom plus cohérent
    private Long idBloc;
    private String nomBloc;
}