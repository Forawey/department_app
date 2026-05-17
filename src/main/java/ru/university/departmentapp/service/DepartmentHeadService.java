package ru.university.departmentapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.university.departmentapp.model.DepartmentHead;
import ru.university.departmentapp.repository.DepartmentHeadRepository;

import java.util.List;

@Service
public class DepartmentHeadService {

    private final DepartmentHeadRepository departmentHeadRepository;

    @Autowired
    public DepartmentHeadService(DepartmentHeadRepository departmentHeadRepository) {
        this.departmentHeadRepository = departmentHeadRepository;
    }

    public List<DepartmentHead> getAllHeads() {
        return departmentHeadRepository.findAll();
    }

    public DepartmentHead getFirstHead() {
        return departmentHeadRepository.findFirstByOrderByIdAsc();
    }

}