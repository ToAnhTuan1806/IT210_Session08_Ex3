package com.example.ex3.controller;

import com.example.ex3.model.dto.WithdrawDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WithdrawTestController {

    @GetMapping("/withdraw")
    public String showForm(Model model) {
        model.addAttribute("withdraw", new WithdrawDto());
        return "withdraw-form";
    }

    @PostMapping("/withdraw")
    public String submit(
            @Valid @ModelAttribute("withdraw") WithdrawDto dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "withdraw-form";
        }

        return "success";
    }
}
