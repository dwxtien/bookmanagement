package com.haui.bookmanagement.repository;

import com.haui.bookmanagement.dto.CategoryCountDTO;
import com.haui.bookmanagement.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {


    @Query("SELECT new com.haui.bookmanagement.dto.CategoryCountDTO(c.name, COUNT(b.id)) " +
            "FROM Category c LEFT JOIN c.books b GROUP BY c.name")
    List<CategoryCountDTO> countBooksByCategoryId();
}
