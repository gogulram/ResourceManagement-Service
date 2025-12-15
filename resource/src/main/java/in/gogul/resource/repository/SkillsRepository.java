package in.gogul.resource.repository;

import in.gogul.resource.model.Skills;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SkillsRepository extends MongoRepository<Skills, String> {
}
