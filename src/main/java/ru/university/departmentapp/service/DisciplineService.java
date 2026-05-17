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

    // Получить все дисциплины
    public List<Discipline> getAllDisciplines() {
        return disciplineRepository.findAll();
    }

    // Найти дисциплину по ID (для страницы деталей)
    public Optional<Discipline> getDisciplineById(Long id) {
        return disciplineRepository.findById(id);
    }

    // Поиск по ключевому слову (с сохранением истории запросов)
    public List<Discipline> searchDisciplines(String keyword) {
        // 1. Сохраняем запрос в историю (как требует ТЗ)
        QueryHistory history = new QueryHistory();
        history.setQueryText(keyword);
        queryHistoryRepository.save(history);

        // 2. Выполняем поиск
        return disciplineRepository.searchByKeyword(keyword);
    }

    // Фильтр дисциплин по учебному плану
    public List<Discipline> getDisciplinesByCurriculumId(Long curriculumId) {
        return disciplineRepository.findByCurriculumId(curriculumId);
    }

}