package ru.university.departmentapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "query_history")
public class QueryHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "query_text", nullable = false)
    private String queryText;

    @Column(name = "query_date")
    private LocalDateTime queryDate;

    @PrePersist
    protected void onCreate() {
        queryDate = LocalDateTime.now();
    }
}