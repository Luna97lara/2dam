package org.example.mispringcito.ui;

import org.example.mispringcito.data.model.Characters;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/characters")
public class CharactersController {
    public String showKeys(Model model) {
        model.addAttribute("name");
        model.addAttribute("country");
        return "characters";
    }
}
