package com.backend.jobportal.company.controller;

import com.backend.jobportal.dto.CompanyDto;
import com.backend.jobportal.entity.Company;
import com.backend.jobportal.service.ICompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/companies")
//@CrossOrigin(origins = "http://localhost:5173")
public class CompanyController {

    private final ICompanyService companyService;

    @Autowired
    public CompanyController(ICompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompany(){
        List<Company> companyList = companyService.getAllCompany();
        return ResponseEntity.ok().body(companyList);
    }
}
