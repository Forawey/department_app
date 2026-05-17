package ru.university.departmentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.university.departmentapp.model.Curriculum;

@Repository
public interface CurriculumRepository extends JpaRepository<Curriculum, Long> { }