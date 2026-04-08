package ss4.javass4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/bai2")
public class MenuController {

    @GetMapping("/menu")
    public String getMenu(@RequestParam(required = false) String category, Model model) {
        if (category == null || category.trim().isEmpty()) {
            model.addAttribute("message", "Hien thi toan bo menu");
        } else {
            model.addAttribute("message", "Menu cho danh muc: " + category);
        }
        return "menu";
    }
}