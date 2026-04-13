package com.api.controller;

import com.api.dto.DepartmentDto;
import com.api.entity.Department;
import com.api.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dept")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
   public ResponseEntity<Department> saveDept(@RequestBody DepartmentDto dto){
       Department saveddept= departmentService.saveDepartment(dto);
       return new ResponseEntity<>(saveddept, HttpStatus.CREATED);
   }

   @GetMapping
    public ResponseEntity<List<Department>> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDept());
   }

   @DeleteMapping("/{dept_Id}")
   public String deleteDepartment(@PathVariable Long dept_Id){
        departmentService.deleteDept(dept_Id);
        return "delete Successfully";
   }

    @GetMapping("/{dept_Id}")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Long dept_Id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(dept_Id));
    }

}
