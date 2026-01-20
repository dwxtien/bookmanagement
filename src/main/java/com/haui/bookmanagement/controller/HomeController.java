package com.haui.bookmanagement.controller;

import com.haui.bookmanagement.dto.CategoryCountDTO;
import com.haui.bookmanagement.repository.CategoryRepository;
import com.haui.bookmanagement.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
    private final CategoryRepository categoryRepository;

    // Inject thông qua Constructor
    public HomeController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/home")
    public String home(Model model) {
        List<CategoryCountDTO> data = categoryRepository.countBooksByCategoryId();

        // Lấy danh sách tên và số lượng
        List<String> labels = data.stream().map(CategoryCountDTO::getName).toList();
        List<Long> counts = data.stream().map(CategoryCountDTO::getCount).toList();

        // Gửi sang HTML (Đã sửa: lables -> labels)
        model.addAttribute("labels", labels);
        model.addAttribute("counts", counts);

        return "home";
    }
}