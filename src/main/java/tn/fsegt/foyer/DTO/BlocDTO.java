package tn.fsegt.foyer.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlocDTO {
    private long idBloc;
    private String nomBloc;
    private long capaciteBloc;
    private Long idFoyer;
    private String nomFoyer;
}