package pe.ffernacu.spring_bash.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.*;
import pe.ffernacu.spring_bash.dto.request.BashRequestDTO;
import pe.ffernacu.spring_bash.dto.response.BashResponseDTO;
import pe.ffernacu.spring_bash.service.IBashService;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/bash")
@RequiredArgsConstructor
public class BashController {

    private final IBashService iBashService;

    @PostMapping("/save")
    public ResponseEntity<Mono<BashResponseDTO>> save(@RequestBody BashRequestDTO requestDTO, ServerHttpRequest serverRequest){
        var result = iBashService.save(requestDTO);
        return ResponseEntity.created(serverRequest.getURI()).body(result);
    }

    @GetMapping("/find/{operationNumber}")
    public ResponseEntity<Mono<BashResponseDTO>> findByOperationNumber(@PathVariable String operationNumber){
        var result = iBashService.findByOperationNumber(operationNumber);
        return ResponseEntity.ok(result);
    }

}
