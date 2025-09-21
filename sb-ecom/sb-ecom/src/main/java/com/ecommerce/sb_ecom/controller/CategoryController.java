package com.ecommerce.sb_ecom.controller;

import com.ecommerce.sb_ecom.config.AppConstant;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.serviceLayer.ServiceLayer;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {


    @Autowired
    private ServiceLayer serviceLayer;

    @GetMapping("/echo")
    //public ResponseEntity<String>echoMessage(@RequestParam(name = "message" , required = false)String message)
    public ResponseEntity<String>echoMessage(@RequestParam(name = "message" , defaultValue = "Hello World")String message)
    {
        return new ResponseEntity<>("EchoMessage: "+message,HttpStatus.OK);
    }


    @GetMapping("/public/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(
        @RequestParam(name = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER,required=false)Integer pageNumber,
         @RequestParam(name = "pageSize",defaultValue = AppConstant.PAGE_SIZE,required=false) Integer pageSize,
        @RequestParam(name = "sortBy",defaultValue = AppConstant.SORT_BY,required=false)String sortBy,
        @RequestParam(name = "sortOrder",defaultValue = AppConstant.SORT_ORDER,required=false)String sortOrder)
     {
        CategoryResponse categoryResponse = serviceLayer.getAllCategories(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
    }


    @PostMapping("/public/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO){
        CategoryDTO savedCategoryDTO = serviceLayer.createCategory(categoryDTO);
        return new ResponseEntity<>(savedCategoryDTO,HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId){
        CategoryDTO deleteAllCategory = serviceLayer.deleteCategory(categoryId);
           return new ResponseEntity<>(deleteAllCategory, HttpStatus.OK);
    }

    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@RequestBody CategoryDTO categoryDTO,
                                                   @PathVariable long categoryId) {
        CategoryDTO savedCategory = serviceLayer.updateCategory(categoryDTO, categoryId);
        return new ResponseEntity<>(savedCategory,HttpStatus.CREATED);
    }

}
