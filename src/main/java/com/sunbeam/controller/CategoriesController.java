package com.sunbeam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.entity.Categories;
import com.sunbeam.service.CategoriesService;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    @Autowired
    private CategoriesService categoryService;

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody Categories category) {
        return ResponseEntity.ok(categoryService.addCategory(category));
    }

    @GetMapping("/show")
    public ResponseEntity<?> showCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }
}

