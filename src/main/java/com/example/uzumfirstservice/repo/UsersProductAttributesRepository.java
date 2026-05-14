package com.example.uzumfirstservice.repo;

import com.example.uzumfirstservice.entity.UsersProductAttributes;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
@Lazy
public interface UsersProductAttributesRepository extends
        JpaRepository<UsersProductAttributes, Long> {

    @Query(value = """
select upa.user_id
from users_product_attributes upa
where upa.product_attribute_id = :productAttributeId
""", nativeQuery = true)
    Long getUserIdByProductAttributeId(Long productAttributeId);

}
