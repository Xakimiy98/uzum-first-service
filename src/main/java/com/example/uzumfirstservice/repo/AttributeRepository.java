package com.example.uzumfirstservice.repo;

import com.example.uzumfirstservice.entity.Attribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AttributeRepository extends JpaRepository <Attribute, Long>{

    @Query(value = """
    select a.* from attribute a
    where a.brand = :brand
    and a.color = :color
    and a.size = :size""",
    nativeQuery = true)
    Attribute findAttribute(String size, String color, String brand);
}
