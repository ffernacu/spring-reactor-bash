package pe.ffernacu.spring_bash.service;

import pe.ffernacu.spring_bash.dto.request.BashRequestDTO;
import pe.ffernacu.spring_bash.dto.response.BashResponseDTO;
import reactor.core.publisher.Mono;

public interface IBashService {
    Mono<BashResponseDTO> save(BashRequestDTO bashRequestDTO);
    Mono<BashResponseDTO> findByOperationNumber(String operationNumber);
}
