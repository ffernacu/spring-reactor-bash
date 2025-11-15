package pe.ffernacu.spring_bash.dto.response;

import lombok.Data;

@Data
public class BashResponseDTO {
    private Integer bashId;
    private String customerType;
    private String customerNumber;
    private String customerName;
    private String accountType;
    private String accountNumber;
    private Double amount;
}

