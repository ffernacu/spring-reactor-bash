package pe.ffernacu.spring_bash.dto.request;

public record BashRequestDTO(
        String customerType,
        String customerNumber,
        String customerName,
        String accountType,
        String accountNumber)
{}
