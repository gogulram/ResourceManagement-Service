package in.gogul.resource.controller;

import in.gogul.resource.model.Project;
import in.gogul.resource.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:4200")
public class ProjectController {

    @Autowired
    ProjectService  projectService ;

    @PostMapping("/addProject")
    public Project addProject(@RequestBody String project) {
        return projectService.addProject(project);
    }

    @GetMapping("/getAllProjects")
    public List<Project> addProject() {
        return projectService.getAllProjects();
    }

}
