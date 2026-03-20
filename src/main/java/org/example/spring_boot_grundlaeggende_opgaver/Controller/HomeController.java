package org.example.spring_boot_grundlaeggende_opgaver.Controller;

import org.example.spring_boot_grundlaeggende_opgaver.Bruger.Bruger;
import org.example.spring_boot_grundlaeggende_opgaver.Service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/bruger")
public class HomeController {

    @Autowired
    private HomeService homeService;

    @GetMapping
    public String side1() {
        return "index";
    }

    @GetMapping("/opret")
    public String opretBrugerForm(Model model) {
        model.addAttribute("bruger", new Bruger());
        return "profil";
    }

    @PostMapping("/opret")
    public String opretBruger(Bruger bruger) {
        homeService.opdaterBruger(bruger);
        return "redirect:/bruger/vis";
    }

    @GetMapping("/vis")
    public String visBruger(Model model) {
        model.addAttribute("bruger", homeService.hentBruger());
        return "show";
    }

    @GetMapping("/rediger")
    public String redigerBrugerForm(Model model) {
        model.addAttribute("bruger", homeService.hentBruger());
        return "rediger_bruger";
    }

    @PostMapping("/opdater")
    public String opdaterBruger(Bruger bruger) {
        homeService.opdaterBruger(bruger);
        return "redirect:/bruger/vis";
    }
}