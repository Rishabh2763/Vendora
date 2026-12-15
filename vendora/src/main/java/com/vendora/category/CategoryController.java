package com.vendora.category;

import java.util.List;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class CategoryController {
  private List<Category> categories = new ArrayList<>();


  @GetMapping("/api/public/categories")
  public List<Category> getAllCategories() {
      return categories;
  }

  @PostMapping("/api/public/category")
  public String createCategory(@RequestBody Category category){
    System.out.println(category.getCategoryName());
    System.out.println(category.getCategoryId());
    categories.add(category);
    return  "Category added Successfully";
  }
}



