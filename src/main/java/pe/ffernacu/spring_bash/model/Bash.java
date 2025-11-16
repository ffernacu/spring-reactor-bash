package pe.ffernacu.spring_bash.model;

import lombok.Data;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("bash")
public class Bash {
    @Id
    private Integer id;
    private String operationNumber;
    private Integer quantity;
    private Double amount;
}
