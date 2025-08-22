package com.vti.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vti.entity.Department;
import com.vti.service.IDepartmentService;

@RestController
@RequestMapping(value = "api/v1/departments") // đặt đg link cho tất cả get post,.. ở dưới
public class DepartmentController {

	@Autowired
	private IDepartmentService service;

	@GetMapping()
	// Trả ra danh sách list department
	public List<Department> getAllDepartments() {
		return service.getAllDepartments();
	}

	
	// Mặc định sẽ phương thức get
	@GetMapping(value = "/{id}") // Lấy id trong department
	public Department getDepartmentByID(@PathVariable(name = "id") int id) { // pathvariable biến sẽ nằm trên đường dẫn
		return service.getDepartmentByID(id);
	}

	@PostMapping()
	public void createDepartment(@RequestBody Department department) {
		service.createDepartment(department);
	}

	@PutMapping(value = "/{id}") // Khi nào muốn đặt đg link sẽ ghi PathVariable
	public void updateDepartment(@PathVariable(name = "id") int id, @RequestBody Department department) {
		department.setId(id);
		service.updateDepartment(department);
	}

	@DeleteMapping(value = "/{id}")
	public void deleteDepartment(@PathVariable(name = "id") int id) {
		service.deleteDepartment(id);
	}
}
