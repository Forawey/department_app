package ru.university.departmentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.university.departmentapp.model.DepartmentHead;

@Repository
public interface DepartmentHeadRepository extends JpaRepository<DepartmentHead, Long> {

    // Найти первого заведующего (для отображения на главной странице)
    DepartmentHead findFirstByOrderByIdAsc();

}