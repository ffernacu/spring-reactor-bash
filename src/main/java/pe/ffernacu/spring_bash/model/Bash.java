package pe.ffernacu.spring_bash.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("bash")
public class Bash {
    @Id
    private Integer id;
    private String customerType;
    private String customerNumber;
    private String customerName;
    private String accountType;
    private String accountNumber;
    private Double amount;
}
