package in.gogul.resource.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.gogul.resource.model.Employee;
import in.gogul.resource.model.EmployeeData;
import in.gogul.resource.model.Project;
import in.gogul.resource.model.Skills;
import in.gogul.resource.repository.EmployeeRepository;
import in.gogul.resource.repository.ProjectRepository;
import in.gogul.resource.repository.SkillsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    ObjectMapper mapper;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    SkillsRepository skillsRepository;

    @Autowired
    ProjectRepository projectRepository;


    public Employee addEmployee(String employee) throws JsonProcessingException {
        Employee employee1 = mapper.readValue(employee, Employee.class);
        return employeeRepository.save(employee1);
    }

    public Employee editEmployee(String employee) throws JsonProcessingException {
        EmployeeData updatedEmployee = mapper.readValue(employee, EmployeeData.class);

        Employee existingEmployee =employeeRepository.findById(updatedEmployee.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        Skills existingskills =skillsRepository.findById(updatedEmployee.getSkillId())
                .orElseThrow(() -> new RuntimeException("skills not found"));

        //editing existing employee
        existingEmployee.setEmployeeId(updatedEmployee.getEmployeeId());
        existingEmployee.setSkill(existingskills);
        return employeeRepository.save(existingEmployee);
    }

    public Employee editEmployeeProject(String employee) throws JsonProcessingException {
        EmployeeData updatedEmployee = mapper.readValue(employee, EmployeeData.class);

        Employee existingEmployee =employeeRepository.findById(updatedEmployee.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        Project project =projectRepository.findById(updatedEmployee.getProjectId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        //editing existing employee
        existingEmployee.setEmployeeId(updatedEmployee.getEmployeeId());
        existingEmployee.setProject(project);
        existingEmployee.setTeamName(updatedEmployee.getTeamName());
        return employeeRepository.save(existingEmployee);
    }

    public Employee deleleEmployeeProject(String employee) throws JsonProcessingException {
        Employee updatedEmployee = mapper.readValue(employee, Employee.class);

        Employee existingEmployee =employeeRepository.findById(updatedEmployee.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        //remove existing project of an employee
        existingEmployee.setProject(null);
        existingEmployee.setTeamName("Team-Ford");
        return employeeRepository.save(existingEmployee);
    }

    public List<Employee> getEmployee(String employeeId) {
        return Collections.singletonList(employeeRepository.findById(employeeId).orElse(null));
    }

    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }




}
