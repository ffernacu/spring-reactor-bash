package pe.ffernacu.spring_bash.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.ffernacu.spring_bash.model.Bash;

public interface IBashRepository extends ReactiveCrudRepository<Bash, Integer> {
}
