package com.example.uzumfirstservice.repo;


import com.example.uzumfirstservice.entity.Category;

import com.example.uzumfirstservice.projections.CategoryProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query(value = "select c.* from category c where c.name = :name"
            ,nativeQuery = true)
    Category findByName(String name);


    Category findByNameAndParent(String childName, Category parent);

    @Query(value = "select * from category where parent_id IS NULL",nativeQuery = true)
    List<CategoryProjection> getParent();

    @Query(value = "select * from category where parent_id = :parentId",nativeQuery = true)
    List<CategoryProjection> getSubs(Long parentId);



}
