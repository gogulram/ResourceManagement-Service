package in.gogul.resource.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.gogul.resource.model.Employee;
import in.gogul.resource.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class ResourceController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/hello")
    public String getResource() {
        return "Hello, World!";
    }

    @PostMapping("/addEmployee")
    public boolean addEmployee(@RequestBody String emp) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        Employee employee = mapper.readValue(emp, Employee.class);
        return employeeService.addEmployee(emp) != null;
    }

    @GetMapping("/getEmployee/{id}")
    public List<Employee> getEmployee(@PathVariable String id) {
        return employeeService.getEmployee(id);
    }

    @GetMapping("/getAllEmployees")
    public List<Employee> getAllEmployees() {
        return employeeService.getEmployees();
    }

    @PutMapping("/addEmployeeSkills")
    public boolean addEmployeeSkills(@RequestBody String emp) throws JsonProcessingException {
        return employeeService.editEmployee(emp) != null;
    }

    @PutMapping("/addEmployeeProject")
    public boolean addEmployeeProject(@RequestBody String emp) throws JsonProcessingException {
        return employeeService.editEmployeeProject(emp) != null;
    }

    @PutMapping("/deleteEmployeeProject")
    public boolean deleteEmployeeProject(@RequestBody String emp) throws JsonProcessingException {
        return employeeService.deleleEmployeeProject(emp) != null;
    }
}
