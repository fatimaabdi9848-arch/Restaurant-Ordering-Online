package com.restaurant.Category;

import com.restaurant.Category.DTO.CategoryRequestDTO;
import com.restaurant.Category.DTO.CategoryResponseDTO;
import com.restaurant.Exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepository categoryRepository;


    @Override
    public List<CategoryResponseDTO> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public CategoryResponseDTO getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        return mapToResponse(category);
    }


    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO request) {

        Category category = new Category();

        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());


        Category saved = categoryRepository.save(category);

        return mapToResponse(saved);
    }


    @Override
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));


        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());


        return mapToResponse(categoryRepository.save(category));
    }


    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));


        categoryRepository.delete(category);
    }



    private CategoryResponseDTO mapToResponse(Category category){

        CategoryResponseDTO response = new CategoryResponseDTO();

        response.setCategoryID(category.getCategoryID());
        response.setCategoryName(category.getCategoryName());
        response.setDescription(category.getDescription());

        return response;
    }

}