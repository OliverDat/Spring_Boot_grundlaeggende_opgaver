package org.example.spring_boot_grundlaeggende_opgaver.Controller;

import org.example.spring_boot_grundlaeggende_opgaver.Service.ToDoService;
import org.springframework.ui.Model;
import org.example.spring_boot_grundlaeggende_opgaver.Bruger.Opgave;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/todo")
public class ToDoController {

    @Autowired
    public ToDoService toDoService;

    @GetMapping
    public String showToDo(Model model) {
        model.addAttribute("opgaver", toDoService.hentAlleOpgaver());
        model.addAttribute("nyOpgave", new Opgave(0, ""));
        return "todo";
    }
    @PostMapping
    public String tilfoejOpgave(Opgave opgave) {
        toDoService.tilfoejOpgave(opgave);
        return "redirect:/todo";
    }
}
