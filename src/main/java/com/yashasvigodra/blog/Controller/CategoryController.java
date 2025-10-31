package com.yashasvigodra.blog.Controller;


import com.yashasvigodra.blog.Config.AppConstants;
import com.yashasvigodra.blog.Service.CategoryService;
import com.yashasvigodra.blog.payloads.ApiResponse;
import com.yashasvigodra.blog.payloads.CategoryDto;
import com.yashasvigodra.blog.payloads.CategoryResponse;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;
    //create
    @PostMapping("/")
    private ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto){
        CategoryDto createCategory = this.categoryService.createCategory(categoryDto);
        return new ResponseEntity<CategoryDto>(createCategory, HttpStatus.CREATED);
    }
    //update
    @PutMapping("/{catId}")
    private ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto categoryDto, @PathVariable Integer catId){
        CategoryDto updatedCategory = this.categoryService.updateCategory(categoryDto,catId);
        return new ResponseEntity<CategoryDto>(updatedCategory, HttpStatus.OK);
    }

    //delete

    @DeleteMapping("/{catId}")
    private ResponseEntity<ApiResponse> DeleteCategory( @PathVariable Integer catId){
        this.categoryService.deleteCategory(catId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("category has been deleted successfully", true), HttpStatus.OK);
    }
    //get
    @GetMapping("/{catId}")
    private ResponseEntity<CategoryDto> getCategory( @PathVariable Integer catId){
      CategoryDto categoryDto = this .categoryService.getCategory(catId);
      return new ResponseEntity<CategoryDto>(categoryDto,HttpStatus.OK);
    }
    //getall

    @GetMapping("/")
    private ResponseEntity<CategoryResponse> getCategories(@RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
                                                           @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize){
        CategoryResponse categories = this.categoryService.getCategories(pageNumber,pageSize);
        return  ResponseEntity.ok(categories);
    }

}
