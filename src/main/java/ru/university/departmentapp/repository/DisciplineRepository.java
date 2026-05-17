package ru.university.departmentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.university.departmentapp.model.Discipline;

import java.util.List;

@Repository
public interface DisciplineRepository extends JpaRepository<Discipline, Long> {

    @Query("SELECT d FROM Discipline d WHERE " +
            "LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.teacher) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Discipline> searchByKeyword(@Param("keyword") String keyword);

    List<Discipline> findByCurriculumId(Long curriculumId);

}