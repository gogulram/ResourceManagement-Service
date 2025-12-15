package in.gogul.resource.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document
public class Project {
    @Id
    private String projectId;
    private String projectName;
    private String projectDescription;
    private String startDate;
    private String endDate;
    private String storyPoints;
}
