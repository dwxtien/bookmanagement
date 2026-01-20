package com.haui.bookmanagement.service;

import com.haui.bookmanagement.entity.Category;
import com.haui.bookmanagement.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public List<Category> findAll(){
        return categoryRepository.findAll();
    }
    public void deleteById(int id){
        categoryRepository.deleteById(id);
    }


}
