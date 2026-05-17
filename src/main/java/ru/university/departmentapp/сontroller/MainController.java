package ru.university.departmentapp.сontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.university.departmentapp.service.CurriculumService;
import ru.university.departmentapp.service.DepartmentHeadService;
import ru.university.departmentapp.service.QueryHistoryService;

@Controller
public class MainController {

    private final DepartmentHeadService departmentHeadService;
    private final CurriculumService curriculumService;
    private final QueryHistoryService queryHistoryService;

    @Autowired
    public MainController(DepartmentHeadService departmentHeadService,
                          CurriculumService curriculumService,
                          QueryHistoryService queryHistoryService) {
        this.departmentHeadService = departmentHeadService;
        this.curriculumService = curriculumService;
        this.queryHistoryService = queryHistoryService;
    }

    // Главная страница
    @GetMapping("/")
    public String index(Model model) {
        // Добавляем данные в модель для отображения на странице
        model.addAttribute("head", departmentHeadService.getFirstHead());
        model.addAttribute("curricula", curriculumService.getAllCurricula());
        model.addAttribute("history", queryHistoryService.getAllHistory());
        return "index";
    }

    // Страница учебных планов
    @GetMapping("/curricula")
    public String curricula(Model model) {
        model.addAttribute("curricula", curriculumService.getAllCurricula());
        return "curricula";
    }

    // Страница контактов
    @GetMapping("/contacts")
    public String contacts(Model model) {
        model.addAttribute("heads", departmentHeadService.getAllHeads());
        return "contacts";
    }

}