package com.example.MyThy.controller;

import com.example.MyThy.entity.Employee;
import com.example.MyThy.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeRepository repository;
    @GetMapping({"/show-employee","/","/list"})
    public ModelAndView showEmployees(){
        ModelAndView mav =  new ModelAndView("list-employees");
        List<Employee> employees = repository.findAll();
        mav.addObject("employees",employees);
        return  mav;
    }
    @GetMapping("/addEmployeeForm")
    public ModelAndView addEmployeeForm(){
        ModelAndView mav = new ModelAndView("add-employee");
        Employee  newEmployee = new Employee();
        mav.addObject("employee",newEmployee);
        mav.addObject("for","new");
        return  mav;
    }
    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute Employee employee){
        repository.save(employee);
        return  "redirect:/list";
    }
    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Long id){
        ModelAndView mav = new ModelAndView("add-employee");
        Employee employee= repository.findById(id).get();
        mav.addObject("employee",employee);
        mav.addObject("for","new");
        return mav;
    }
    @GetMapping("/deleteEmployee")
    public String deleteEmployee(@RequestParam Long id){
        repository.deleteById(id);
        return  "redirect:/list";
    }
}
