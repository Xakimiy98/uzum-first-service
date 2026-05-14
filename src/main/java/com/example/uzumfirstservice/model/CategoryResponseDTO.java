package com.example.uzumfirstservice.model;

import com.example.uzumfirstservice.entity.Category;
import com.example.uzumfirstservice.projections.CategoryProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDTO {
    private Long id;
    private String parentName;
    private String childName;


//    public CategoryResponseDTO map(CategoryProjection p){
//        CategoryResponseDTO category = new CategoryResponseDTO();
//        category.setId(p.getId());
//        category.setChildName();
//        category.setParent();
//    }

}
