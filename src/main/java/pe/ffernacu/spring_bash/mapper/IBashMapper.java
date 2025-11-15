package pe.ffernacu.spring_bash.mapper;

import org.mapstruct.Mapper;
import pe.ffernacu.spring_bash.dto.request.BashRequestDTO;
import pe.ffernacu.spring_bash.dto.response.BashResponseDTO;
import pe.ffernacu.spring_bash.model.Bash;

@Mapper
public interface IBashMapper {
    Bash maptoModel(BashRequestDTO requestDTO);
    BashResponseDTO mapToResponse(Bash bash);
}
