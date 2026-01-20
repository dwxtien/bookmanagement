package com.haui.bookmanagement.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal price;
    private String publisher;
    private Integer quantity;

    @Column(name = "image_url")
    private String image_url;
private Date created_at;
    @Column(name = "publish_year")
    private Integer publish_year;

    @Column(name = "author_name")
    private String author_name;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
