package com.vendora.category;

public class Category {
  private Long categoryId;
  private String categoryName;
  
  public Category(Long categoryId, String categoryName){
    this.categoryId=categoryId;
    this.categoryName=categoryName;
  }

    /**
     * @return Long return the categoryId
     */
    public Long getCategoryId() {
        return categoryId;
    }

    /**
     * @param categoryId the categoryId to set
     */
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * @return String return the categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * @param categoryName the categoryName to set
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
