package ru.university.departmentapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "department_heads")
public class DepartmentHead {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;

    private String cabinet;
}