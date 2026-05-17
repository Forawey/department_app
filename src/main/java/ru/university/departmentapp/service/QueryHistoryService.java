package ru.university.departmentapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.university.departmentapp.model.QueryHistory;
import ru.university.departmentapp.repository.QueryHistoryRepository;

import java.util.List;

@Service
public class QueryHistoryService {

    private final QueryHistoryRepository queryHistoryRepository;

    @Autowired
    public QueryHistoryService(QueryHistoryRepository queryHistoryRepository) {
        this.queryHistoryRepository = queryHistoryRepository;
    }

    public List<QueryHistory> getAllHistory() {
        return queryHistoryRepository.findAllByOrderByQueryDateDesc();
    }

}