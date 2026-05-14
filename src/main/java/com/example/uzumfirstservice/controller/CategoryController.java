package com.example.uzumfirstservice.controller;


import com.example.uzumfirstservice.model.CategoryResponse;
import com.example.uzumfirstservice.model.CategoryResponseDTO;
import com.example.uzumfirstservice.model.PriceResponseDTO;
import com.example.uzumfirstservice.model.ProductAttributeModel;
import com.example.uzumfirstservice.projections.CategoryProjection;
import com.example.uzumfirstservice.security.MyUserDetails;
import com.example.uzumfirstservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PreAuthorize("hasAnyRole('ADMIN', 'ORGANIZATION')")
    @PostMapping("/add-category")
    public String addCategory(@AuthenticationPrincipal MyUserDetails myUserDetails,
                              @RequestBody CategoryResponse response) {
        return categoryService.addCategory(myUserDetails,
                response.getCategoryResponseDTO(),
                response.getProductResponseDTO(),
                response.getAttributeResponseDTO(),
                response.getPriceResponseDTO());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ORGANIZATION')")
    @PostMapping("/update-price")
    public void changePrice(@RequestBody PriceResponseDTO priceResponse,
                            @RequestParam Long productAttributeId){
        categoryService.changePrice(priceResponse, productAttributeId);
    }

    @GetMapping("/get-product")
    public List<ProductAttributeModel> getProductAttributeByProductId(
            @RequestParam Long productId){
        return categoryService.getProductAttributeByProductId(productId);
    }

//    @GetMapping("/get-categories")
//    public List<CategoryResponseDTO> getAllCategories(){
//        return categoryService.getAllCategories();
//    }

    @GetMapping("/get-products-of-category")
    public List<ProductAttributeModel> getProductAttributeByCategoryId(
            @RequestParam Long categoryId){
        return categoryService.getAllByCategoryId(categoryId);
    }

    @GetMapping("/search")
    public List<ProductAttributeModel> getProductFromSearch(@RequestParam String keyword){
        return categoryService.search(keyword);
    }


}

