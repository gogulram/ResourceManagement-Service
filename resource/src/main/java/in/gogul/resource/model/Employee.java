package in.gogul.resource.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@NoArgsConstructor
@Data
@Document
public class Employee {

    @Id
    private String employeeId;
    private String name;
    private Skills skill;
    private String teamName ="Default Team";
    private Project project;
}