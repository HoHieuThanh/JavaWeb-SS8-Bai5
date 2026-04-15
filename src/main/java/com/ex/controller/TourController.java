package com.ex.controller;

import com.ex.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("tour") TourDto dto,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "create-tour";
        }

        model.addAttribute("success", "Tạo tour thành công!");
        return "create-tour";
    }
}
