package com.uasjavawebprogramming.controller;

import com.uasjavawebprogramming.model.Category;
import com.uasjavawebprogramming.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    // ==========================
    // MENAMPILKAN SEMUA DATA
    // ==========================
    @GetMapping("/")
    public String viewHomePage(Model model){

        model.addAttribute("listCategory",
                categoryRepository.findAll());

        return "index";
    }

    // ==========================
    // FORM TAMBAH DATA
    // ==========================
    @GetMapping("/new")
    public String showNewForm(Model model){

        Category category = new Category();

        model.addAttribute("category", category);

        return "form";
    }

    // ==========================
    // SIMPAN DATA
    // ==========================
    @PostMapping("/save")
    public String saveCategory(
            @ModelAttribute("category") Category category){

        categoryRepository.save(category);

        return "redirect:/";
    }

    // ==========================
    // FORM EDIT
    // ==========================
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable("id") Integer id,
            Model model){

        Optional<Category> optional =
                categoryRepository.findById(id);

        if(optional.isPresent()){

            model.addAttribute("category",
                    optional.get());

            return "form";
        }

        return "redirect:/";
    }

    // ==========================
    // DELETE DATA
    // ==========================
    @GetMapping("/delete/{id}")
    public String deleteCategory(
            @PathVariable("id") Integer id){

        categoryRepository.deleteById(id);

        return "redirect:/";
    }

}