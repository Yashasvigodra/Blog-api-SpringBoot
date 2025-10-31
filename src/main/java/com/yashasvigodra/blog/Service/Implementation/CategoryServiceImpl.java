package com.yashasvigodra.blog.Service.Implementation;

import com.yashasvigodra.blog.Entities.Category;
import com.yashasvigodra.blog.Exceptions.ResourceNotFoundException;
import com.yashasvigodra.blog.Repository.CategoryRepo;
import com.yashasvigodra.blog.Service.CategoryService;
import com.yashasvigodra.blog.payloads.CategoryDto;
import com.yashasvigodra.blog.payloads.CategoryResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category cat= this.modelMapper.map(categoryDto, Category.class);
        Category addedCat = this.categoryRepo.save(cat);
        return this.modelMapper.map(addedCat,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
        Category cat= this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category","Category_Id",categoryId ));
        cat.setCategoryTitle(categoryDto.getCategoryTitle());
        cat.setCategoryDescription(categoryDto.getCategoryDescription());

        Category updatedcat= this.categoryRepo.save(cat);
        return this.modelMapper.map(updatedcat , CategoryDto.class);
    }

    @Override
    public void deleteCategory(Integer CategoryId) {
         Category cat=this.categoryRepo.findById(CategoryId).orElseThrow(()-> new ResourceNotFoundException("Category", "category id", CategoryId));
         this.categoryRepo.delete(cat);
    }

    @Override
    public CategoryDto getCategory(Integer categoryId) {
        Category cat = this.categoryRepo.findById(categoryId)
                .orElseThrow(()-> new ResourceNotFoundException("Category", " category id", categoryId));
           return this.modelMapper.map(cat,CategoryDto.class);
    }

    @Override
    public CategoryResponse getCategories(Integer pageNumber, Integer pageSize) {
        Pageable p= PageRequest.of(pageNumber, pageSize);
        Page<Category> pageCat=this.categoryRepo.findAll(p);
        List<Category> categories= pageCat.getContent();
         List<CategoryDto> catDtos = categories.stream().map((cat)->this.modelMapper.map(cat,CategoryDto.class)).collect((Collectors.toList()));

         CategoryResponse categoryResponse = new CategoryResponse();
         categoryResponse.setContent(catDtos);
         categoryResponse.setPageNumber(pageCat.getNumber());
         categoryResponse.setPageSize(pageCat.getSize());
         categoryResponse.setTotalPages(pageCat.getTotalPages());
         categoryResponse.setTotalElements(pageCat.getTotalElements());
         categoryResponse.setLastPage(pageCat.isLast());
           return categoryResponse;
    }
}
