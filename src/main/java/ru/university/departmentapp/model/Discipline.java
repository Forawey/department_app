package ru.university.departmentapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "disciplines")
public class Discipline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "teacher", nullable = false, length = 100)
    private String teacher;

    @Column(name = "semester", nullable = false)
    private Integer semester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curriculum_id")
    private Curriculum curriculum;

    @Column(name = "rpd_content", columnDefinition = "TEXT")
    private String rpdContent;

    @Column(name = "fos_content", columnDefinition = "TEXT")
    private String fosContent;

    public Discipline() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }

    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }

    public Curriculum getCurriculum() { return curriculum; }
    public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }

    public String getRpdContent() { return rpdContent; }
    public void setRpdContent(String rpdContent) { this.rpdContent = rpdContent; }

    public String getFosContent() { return fosContent; }
    public void setFosContent(String fosContent) { this.fosContent = fosContent; }
}