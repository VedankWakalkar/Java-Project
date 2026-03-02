package com.ecommerce.project.service;

import com.ecommerce.project.exceptions.APIExceptions;
import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{
//    private List<Category> categories = new ArrayList<>();
    private Long nextId =1L;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategory() {
        if (categoryRepository.findAll().isEmpty()){
            throw new APIExceptions("No Categories Found");
        }
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {

        // IMPORTANT: do NOT set categoryId manually when using @GeneratedValue

        Category savedCategory = categoryRepository.findByCategoryName(category.getCategoryName());
        if(savedCategory != null){
            throw new APIExceptions("Catgory with the name"+category.getCategoryName()+" Already Exists !");
        }
//        category.setCategoryId(nextId++);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId){

//        Implemented Before JpARepository
//        List<Category> categories = categoryRepository.findAll();
//        Category category = categories.stream()
//                .filter(c->c.getCategoryId().equals(categoryId))
//                .findFirst()
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not Found"));
//        categoryRepository.delete(category);
//        return "Category with id = "+categoryId+" deleted successfully.";

        Category savedCategory = categoryRepository.findById(categoryId)
                .orElseThrow(()-> new ResourceNotFoundException("Category","CategoryId", categoryId));
        categoryRepository.deleteById(categoryId);
        return "Category with Category Id - "+ categoryId+ " deleted Successfully!";
    }

    @Override
    public Category updateCategory( Category category , Long categoryId){

//         Implemented before JpAReposistory
//        List<Category> categories = categoryRepository.findAll();
//        Optional<Category> optionalCategory = categories.stream()
//                .filter(c-> c.getCategoryId().equals(categoryId))
//                .findFirst();
//        if(optionalCategory.isPresent()){
//            Category existingCategory = optionalCategory.get();
//            existingCategory.setCategoryName(category.getCategoryName());
//            Category savedCategory = categoryRepository.save(existingCategory);
//            return savedCategory;
//        existingCategory.setCategoryId(category.getCategoryId());
//        }else{
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category Not Found");
//        }

        Category savedCategory = categoryRepository
                .findById(categoryId)
                .orElseThrow(()-> new ResourceNotFoundException("Category","CategoryId", categoryId));
        category.setCategoryId(categoryId);
        savedCategory = categoryRepository.save(category);
        return savedCategory;
    }
}
