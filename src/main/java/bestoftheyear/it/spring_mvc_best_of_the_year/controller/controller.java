package bestoftheyear.it.spring_mvc_best_of_the_year.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/")

public class controller {

    @GetMapping("/")
    public String homepage(Model model) {
        @SuppressWarnings("unused")
        String name = "Renato";
        return "/index";
    }
    

}
