package com.haui.bookmanagement.controller;

import com.haui.bookmanagement.entity.Category;
import com.haui.bookmanagement.repository.CategoryRepository;
import com.haui.bookmanagement.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/category")
    public String category(Model model){

        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories",categories);
        return "category";
    }

    @GetMapping("/category/delete/{id}")
    public String delete(@PathVariable("id") int id){
        categoryService.deleteById(id);
    return "redirect:/category";
    }
}
