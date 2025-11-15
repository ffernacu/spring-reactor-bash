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

    @PostMapping("/saveBash")
    public ResponseEntity<Mono<BashResponseDTO>> saveBash(@RequestBody BashRequestDTO requestDTO, ServerHttpRequest serverRequest){
        var result = iBashService.save(requestDTO);
        return ResponseEntity.created(serverRequest.getURI()).body(result);
    }

    @GetMapping("/listBash")
    public ResponseEntity<Mono<BashResponseDTO>> findById(@PathVariable Integer id){
        var result = iBashService.findById(id);
        return ResponseEntity.ok(result);
    }

}
