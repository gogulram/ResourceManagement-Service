package in.gogul.resource.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.gogul.resource.model.Project;
import in.gogul.resource.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
   public ProjectRepository projectRepository;

    ObjectMapper mapper = new ObjectMapper();

    public Project addProject(String project) {
        // Logic to add project
        Project projectObject = null;
        try {
            projectObject = mapper.readValue(project, Project.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        if(projectObject!=null && projectObject.getStartDate()==null){
            projectObject.setStartDate(String.valueOf(LocalDate.now()));
        }

        //default 10 days project duration
        if(projectObject!=null && projectObject.getEndDate()==null){
            projectObject.setEndDate(String.valueOf(LocalDate.now().plusDays(10)));
        }
        return projectRepository.save(projectObject);
    }
    public List<Project> getAllProjects() {
        // Logic to add project
        return projectRepository.findAll();
    }
}
