package com.backend.jobportal.service.Impl;

import com.backend.jobportal.entity.Company;
import com.backend.jobportal.repository.CompanyRepository;
import com.backend.jobportal.service.ICompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ICompanyServiceImpl implements ICompanyService{

    private final CompanyRepository companyRepository;

    public ICompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompany() {
        return companyRepository.findAll();
    }

}
