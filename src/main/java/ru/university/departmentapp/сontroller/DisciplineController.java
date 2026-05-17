package ru.university.departmentapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.university.departmentapp.model.Discipline;
import ru.university.departmentapp.service.CurriculumService;
import ru.university.departmentapp.service.DisciplineService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/disciplines")
public class DisciplineController {

    private final DisciplineService disciplineService;
    private final CurriculumService curriculumService;

    @Autowired
    public DisciplineController(DisciplineService disciplineService,
                                CurriculumService curriculumService) {
        this.disciplineService = disciplineService;
        this.curriculumService = curriculumService;
    }

    @GetMapping
    public String listDisciplines(Model model) {
        List<Discipline> disciplines = disciplineService.getAllDisciplines();
        model.addAttribute("disciplines", disciplines);
        model.addAttribute("curricula", curriculumService.getAllCurricula());
        return "disciplines";
    }

    // Поиск по ключевому слову (сохраняет историю запроса)
    @PostMapping("/search")
    public String searchDisciplines(@RequestParam("keyword") String keyword, Model model) {
        List<Discipline> disciplines;
        if (keyword == null || keyword.trim().isEmpty()) {
            // Если ключевое слово пустое — показать все дисциплины
            disciplines = disciplineService.getAllDisciplines();
        } else {
            // Ищем и автоматически сохраняем запрос в историю
            disciplines = disciplineService.searchDisciplines(keyword.trim());
        }
        model.addAttribute("disciplines", disciplines);
        model.addAttribute("curricula", curriculumService.getAllCurricula());
        model.addAttribute("keyword", keyword);  // чтобы показать, что искали
        return "disciplines";
    }

    @GetMapping("/filter")
    public String filterDisciplines(@RequestParam("curriculumId") Long curriculumId, Model model) {
        List<Discipline> disciplines;
        if (curriculumId == null || curriculumId == 0) {
            // Если 0 — показать все дисциплины (сброс фильтра)
            disciplines = disciplineService.getAllDisciplines();
        } else {
            disciplines = disciplineService.getDisciplinesByCurriculumId(curriculumId);
        }
        model.addAttribute("disciplines", disciplines);
        model.addAttribute("curricula", curriculumService.getAllCurricula());
        return "disciplines";
    }

    @GetMapping("/{id}")
    public String disciplineDetail(@PathVariable Long id, Model model) {
        Optional<Discipline> disciplineOpt = disciplineService.getDisciplineById(id);
        if (disciplineOpt.isPresent()) {
            model.addAttribute("discipline", disciplineOpt.get());
            return "discipline-detail";
        } else {
            // Если дисциплина не найдена — вернуться к списку
            return "redirect:/disciplines";
        }
    }

}