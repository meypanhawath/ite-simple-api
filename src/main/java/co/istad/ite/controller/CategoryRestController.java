package co.istad.ite.controller;


import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import co.istad.ite.model.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryRestController {

    private final CategoryService categoryService;


    @GetMapping("")
    public Map<String, Object> getAllCategories(){

        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", categoryService.findAllCategories())
        );

        return response;
    }


    @GetMapping("{id}")
    public Map<String, Object> getCategoryById(@PathVariable Integer id){

        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", categoryService.findCategoryById(id))
        );

        return response;
    }

    @PostMapping("")
    public Map<String, Object> createCategory(@Validated @RequestBody CreateCategoryRequest createCategoryRequest){

        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", categoryService.createCategory(createCategoryRequest))
        );

        return response;
    }


    @PatchMapping("{id}")
    public Map<String, Object> patchCategoryById(@PathVariable Integer id,
                                                 @RequestBody CreateCategoryRequest createCategoryRequest){

        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", categoryService.patchCategory(id, createCategoryRequest))
        );

        return response;
    }

    @DeleteMapping("{id}")
    public Map<String, Object> deleteCategoryById(@PathVariable Integer id){

        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", categoryService.deleteCategoryById(id))
        );
        return response;
    }
}
