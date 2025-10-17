package com.example.sprboot.controller;

import com.example.sprboot.model.Employee;
import com.example.sprboot.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // READ: Lấy và hiển thị danh sách tất cả nhân viên (đã có)
    @RequestMapping(value = "/")
    public String getAllEmployee(Model model) {
        List<Employee> employees = employeeRepository.findAll();
        model.addAttribute("employees", employees);
        return "employeeList";
    }

    // READ: Lấy và hiển thị chi tiết một nhân viên (đã có)
    @RequestMapping(value = "/{id}")
    public String getEmployeeById(@PathVariable(value = "id") Long id, Model model) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        model.addAttribute("employee", employee);
        return "employeeDetail";
    }

    // CREATE: Hiển thị form để thêm mới nhân viên
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employeeAdd"; // Trả về file employeeAdd.html
    }

    // CREATE: Xử lý việc thêm mới nhân viên
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute("employee") Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/"; // Chuyển hướng về trang danh sách
    }

    // UPDATE: Hiển thị form để chỉnh sửa nhân viên
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable(value = "id") Long id, Model model) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        model.addAttribute("employee", employee);
        return "employeeEdit"; // Trả về file employeeEdit.html
    }

    // UPDATE: Xử lý việc cập nhật nhân viên
    @PostMapping("/edit")
    public String updateEmployee(@ModelAttribute("employee") Employee employee) {
        employeeRepository.save(employee); // Hàm save() dùng cho cả thêm mới và cập nhật
        return "redirect:/";
    }

    // DELETE: Xóa một nhân viên
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable(value = "id") Long id) {
        employeeRepository.deleteById(id);
        return "redirect:/";
    }
}