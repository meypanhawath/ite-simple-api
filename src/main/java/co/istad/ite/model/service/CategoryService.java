package co.istad.ite.model.service;

import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> findAllCategories();
    CategoryResponse findCategoryById(Integer id);
    CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest);
    CategoryResponse patchCategory(Integer id, CreateCategoryRequest createCategoryRequest);
    Integer deleteCategoryById(Integer id);
}
