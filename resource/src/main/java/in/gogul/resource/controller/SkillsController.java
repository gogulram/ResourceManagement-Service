package in.gogul.resource.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.gogul.resource.model.Employee;
import in.gogul.resource.model.Skills;
import in.gogul.resource.service.SkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController()
public class SkillsController {

    @Autowired
    public SkillsService skillsService;

    @GetMapping("/getAllSkills")
    public List<Skills> getAllSKills()
    {
        return skillsService.getAllSKills();
    }

    @PostMapping("/addSkills")
    public Skills addSkills(@RequestBody String skills) throws JsonProcessingException {

        return skillsService.addSkills(skills);
    }

}
