package ru.university.departmentapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.university.departmentapp.model.Discipline;
import ru.university.departmentapp.model.QueryHistory;
import ru.university.departmentapp.repository.DisciplineRepository;
import ru.university.departmentapp.repository.QueryHistoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DisciplineService {

    private final DisciplineRepository disciplineRepository;
    private final QueryHistoryRepository queryHistoryRepository;

    @Autowired
    public DisciplineService(DisciplineRepository disciplineRepository,
                             QueryHistoryRepository queryHistoryRepository) {
        this.disciplineRepository = disciplineRepository;
        this.queryHistoryRepository = queryHistoryRepository;
    }

    public List<Discipline> getAllDisciplines() {
        return disciplineRepository.findAll();
    }

    public Optional<Discipline> getDisciplineById(Long id) {
        return disciplineRepository.findById(id);
    }

    public List<Discipline> searchDisciplines(String keyword) {
        QueryHistory history = new QueryHistory();
        history.setQueryText(keyword);
        queryHistoryRepository.save(history);

        return disciplineRepository.searchByKeyword(keyword);
    }

    public List<Discipline> getDisciplinesByCurriculumId(Long curriculumId) {
        return disciplineRepository.findByCurriculumId(curriculumId);
    }

}