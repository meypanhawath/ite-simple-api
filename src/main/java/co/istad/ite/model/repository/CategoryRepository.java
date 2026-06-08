package co.istad.ite.model.repository;

import co.istad.ite.model.entity.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class CategoryRepository {

    List<Category> categories = new ArrayList<>(
            List.of(new Category(1, "Phone", "This is category for phone", false),
                    new Category(2, "Laptop", "This is category for laptop", false),
                    new Category(3, "Accessary", "This is category for Accessory", false))
    );

    public List<Category> getAllCategories(){
        return categories;
    }

    public Category getCategoryById(Integer id){
        return categories.stream()
                .filter(category -> category.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Category Id not found"));
    }

    public Category createCategory(Category category){
        categories.add(category);
        return category;
    }

    public Category patchCategoryById(Integer id, Category category){
        Category patchCategory = getCategoryById(id);
        categories.set(id, category);
        return category;
    }

    public void deleteCategoryById(Integer id){
        Category category = getCategoryById(id);
        if (category.getId().equals(id)){
            categories.remove(category);
        }
    }
}
