package pe.ffernacu.spring_bash.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.ffernacu.spring_bash.dto.request.BashRequestDTO;
import pe.ffernacu.spring_bash.dto.response.BashResponseDTO;
import pe.ffernacu.spring_bash.model.Bash;

@Mapper
public interface IBashMapper {

    Bash mapToModel(BashRequestDTO requestDTO);

    @Mapping(target = "bashId", source = "id")
    BashResponseDTO mapToResponse(Bash bash);
}
