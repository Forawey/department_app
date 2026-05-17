package ru.university.departmentapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "disciplines")
public class Discipline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String teacher;

    @Column(nullable = false)
    private Integer semester;

    @ManyToOne
    @JoinColumn(name = "curriculum_id")
    private Curriculum curriculum;

    @Column(name = "rpd_content", columnDefinition = "TEXT")
    private String rpdContent;    // Рабочая программа дисциплины

    @Column(name = "fos_content", columnDefinition = "TEXT")
    private String fosContent;    // Фонд оценочных средств
}