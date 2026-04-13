package com.api.service;

import com.api.dto.DepartmentDto;
import com.api.entity.Department;
import com.api.repo.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private  DepartmentRepo departmentRepo;

    public Department saveDepartment(DepartmentDto dto){
        Department dept=new Department();
        dept.setDept_Name(dto.getDept_Name());
        return departmentRepo.save(dept);
    }

   public List<Department> getAllDept(){

       return departmentRepo.findAll();
    }

    public String deleteDept(Long id){
         departmentRepo.deleteById(id);
         return "Delete Successfully";
    }

    public DepartmentDto getDepartmentById(Long dept_Id) {

        Department department = departmentRepo.findById(dept_Id)
                .orElseThrow(() -> new RuntimeException("Department Not Found"));

        DepartmentDto dto = new DepartmentDto();
        dto.setDept_Id(department.getDept_Id());
        dto.setDept_Name(department.getDept_Name());


        return dto;
    }
}
