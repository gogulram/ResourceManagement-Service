package in.gogul.resource.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.gogul.resource.model.Skills;
import in.gogul.resource.repository.SkillsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillsService {
    
    ObjectMapper mapper = new ObjectMapper();

    @Autowired
    public SkillsRepository skillsRepository;

    public List<Skills> getAllSKills() {
        return skillsRepository.findAll();
    }

    public Skills addSkills(String skills) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        Skills skill = mapper.readValue(skills, Skills.class);
        return skillsRepository.save(skill);
    }
}
