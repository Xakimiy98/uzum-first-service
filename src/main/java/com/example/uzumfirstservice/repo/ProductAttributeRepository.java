package com.example.uzumfirstservice.repo;

import com.example.uzumfirstservice.entity.ProductAttribute;
import com.example.uzumfirstservice.model.ProductAttributeModel;
import com.example.uzumfirstservice.projections.ProductAttributeProjection;
import com.example.uzumfirstservice.projections.StatisticProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductAttributeRepository extends
        JpaRepository<ProductAttribute, Long> {
    @Query(value = """
select 
    pa.id as id,
    p.id as productId,
    p.name as productName,
    a.id as attributeId,
    a.color as attributeColor,
    a.size as attributeSize,
    a.brand as attributeBrand,
    pr.id as priceId,
    pr.price as pricePrice,
    pr.currency as priceCurrency
from product_attribute pa
join attribute a on pa.attribute_id = a.id
join product p on pa.product_id = p.id
left join price pr on pr.product_attribute_id = pa.id
and pr.active = true
where pa.product_id = :productId
""", nativeQuery = true)
    List<ProductAttributeProjection> getAllByProductId(Long productId);

    @Query(value = """
select 
    pa.id as id,
    p.id as productId,
    p.name as productName,
    a.id as attributeId,
    a.color as attributeColor,
    a.size as attributeSize,
    a.brand as attributeBrand,
    pr.id as priceId,
    pr.price as pricePrice,
    pr.currency as priceCurrency
from product p
left join product_attribute pa on pa.product_id = p.id
left join attribute a on pa.attribute_id = a.id
left join price pr on pr.product_attribute_id = pa.id
    and pr.active = true 
where p.category_id = :categoryId
""", nativeQuery = true)
    List<ProductAttributeProjection> getAllByCategoryId(Long categoryId);


    @Query(value = """
    select p.name as productName,
           pr.price as priceOfProduct,
           o.price as boughtPriceOfProduct,
           pr.currency as currencyOfPrice,
           o.count as countOfSoldProduct,
           pr.saved_price_date_time as priceChangeTime,
           o.time_of_order as timeOfSold,
           p.count_of_product as quantityOfRemainingProduction
           from product_attribute pa
    left join product p on pa.product_id = p.id
    left join users_product_attributes upa on pa.id = upa.product_attribute_id
    left join attribute a on pa.attribute_id = a.id
    left join price pr on pa.id = pr.product_attribute_id
            and pr.active = true
    left join orders o on pa.id = o.product_attribute_id
    where pa.id = :productAttributeId
    and (:userId is null  or upa.user_id = :userId)
    
""",nativeQuery = true)
    List<StatisticProjection> getStatisticOfProduct(Long userId, Long productAttributeId);


    @Query(value = """
    select distinct pa.id as id,
    p.id as productId,
    p.name as productName,
    a.id as attributeId,
    a.color as attributeColor,
    a.size as attributeSize,
    a.brand as attributeBrand,
    pr.id as priceId,
    pr.price as pricePrice,
    pr.currency as priceCurrency
    from product p
    left join public.product_attribute pa on p.id = pa.product_id
    left join attribute a on pa.attribute_id = a.id
    left join price pr on pa.id = pr.product_attribute_id
    and pr.active = true
    where lower(p.name) like lower(concat('%',:keyword,'%'))
    or lower(a.color) like lower(concat('%',:keyword,'%'))
    or lower(a.size) like lower(concat('%',:keyword,'%'))
    or lower(a.brand) like lower(concat('%',:keyword,'%'))
""", nativeQuery = true)
    List<ProductAttributeProjection> search(String keyword);
}
