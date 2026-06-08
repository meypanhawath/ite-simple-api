package co.istad.ite.model.service.impl;


import co.istad.ite.mapper.CategoryMapper;
import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import co.istad.ite.model.entity.Category;
import co.istad.ite.model.repository.CategoryRepository;
import co.istad.ite.model.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;


    @Override
    public List<CategoryResponse> findAllCategories() {
        return categoryRepository.getAllCategories()
                .stream()
                .map(categoryMapper::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse findCategoryById(Integer id) {
        return categoryMapper.mapToResponse(categoryRepository.getCategoryById(id));
    }

    @Override
    public CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest) {
        Category newCategory = categoryMapper.mapToEntity(createCategoryRequest);
        newCategory.setId(new Random().nextInt(99));
        categoryRepository.createCategory(newCategory);
        return categoryMapper.mapToResponse(newCategory);
    }

    @Override
    public CategoryResponse patchCategory(Integer id, CreateCategoryRequest createCategoryRequest) {
        Category updateCategory = categoryMapper.mapToEntity(createCategoryRequest);
        return categoryMapper.mapToResponse(categoryRepository.patchCategoryById(id, updateCategory));
    }

    @Override
    public Integer deleteCategoryById(Integer id) {
        categoryRepository.deleteCategoryById(id);
        return 1;
    }
}
