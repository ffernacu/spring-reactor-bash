package pe.ffernacu.spring_bash.dto.request;

public record BashRequestDTO(
        String operationNumber,
        Integer quantity,
        Double amount)
{}
