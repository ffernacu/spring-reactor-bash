package pe.ffernacu.spring_bash.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.ffernacu.spring_bash.dto.request.BashRequestDTO;
import pe.ffernacu.spring_bash.dto.response.BashResponseDTO;
import pe.ffernacu.spring_bash.mapper.IBashMapper;
import pe.ffernacu.spring_bash.repository.IBashRepository;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BashServiceImpl implements IBashService{

    private final IBashRepository iBashRepository;
    private final IBashMapper iBashMapper;

    @Override
    public Mono<BashResponseDTO> save(BashRequestDTO bashRequestDTO) {
        return iBashRepository.findByOperationNumber(bashRequestDTO.operationNumber())
                .switchIfEmpty(iBashRepository.save(iBashMapper.mapToModel(bashRequestDTO)))
                .map(iBashMapper::mapToResponse);
    }

    @Override
    public Mono<BashResponseDTO> findByOperationNumber(String operationNumber) {
        return iBashRepository.findByOperationNumber(operationNumber)
                .map(iBashMapper::mapToResponse);
    }

}
