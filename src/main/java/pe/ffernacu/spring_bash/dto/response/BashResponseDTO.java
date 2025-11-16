package pe.ffernacu.spring_bash.dto.response;

import lombok.Data;

@Data
public class BashResponseDTO {
    private Integer bashId;
    private String operationNumber;
    private Integer quantity;
    private Double amount;
}

