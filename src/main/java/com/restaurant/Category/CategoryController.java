package com.restaurant.Category;

import com.restaurant.Category.DTO.CategoryRequestDTO;
import com.restaurant.Category.DTO.CategoryResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories(){

        return ResponseEntity.ok(
                categoryService.getAllCategories()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                categoryService.getCategoryById(id)
        );

    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(
            @Valid @RequestBody CategoryRequestDTO request){


        return new ResponseEntity<>(
                categoryService.createCategory(request),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequestDTO request){


        return ResponseEntity.ok(
                categoryService.updateCategory(id, request)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Long id){


        categoryService.deleteCategory(id);


        return ResponseEntity.ok(
                "Category deleted successfully"
        );

    }

}