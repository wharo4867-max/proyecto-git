
package ec.edu.utm.rescate.repository;

import ec.edu.utm.rescate.model.Rescate;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RescateRepository extends MongoRepository<Rescate, String> {
}
