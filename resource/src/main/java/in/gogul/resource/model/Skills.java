package in.gogul.resource.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Skills {

    @Id
    private String skillId;
    private String skillName;
    private ExpertiseLevel expertiseLevel;

}
