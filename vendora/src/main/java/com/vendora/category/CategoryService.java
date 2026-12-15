package com.vendora.category;

import java.util.List;

public interface CategoryService {
  List<Category> getAllCategories();
  void createCategory(Category category);
}
