package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.*;
import com.example.uzumfirstservice.model.*;
import com.example.uzumfirstservice.projections.CategoryProjection;
import com.example.uzumfirstservice.projections.ProductAttributeProjection;
import com.example.uzumfirstservice.repo.*;
import com.example.uzumfirstservice.security.MyUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final AttributeRepository attributeRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ProductAttributeRepository productAttributeRepository;

    private final UserRepository userRepository;
    private final UsersProductAttributesRepository usersProductAttributesRepository;
    private final PriceRepository priceRepository;

    public String addCategory(MyUserDetails userDetails,
                              CategoryResponseDTO categoryResponse,
                              ProductResponseDTO productResponse,
                              AttributeResponseDTO attributeResponse,
                              PriceResponseDTO priceResponse) {

        User user = userRepository.findUserByEmail(userDetails.getUsername());

        Category category = getCategory(categoryResponse.getChildName()
                ,categoryResponse.getParentName());
        Product product = getProduct(productResponse);
        Attribute attribute = getAttribute(attributeResponse);


        category.getProducts().add(product);
        categoryRepository.save(category);
        product.setCategory(category);
        productRepository.save(product);

        ProductAttribute productAttribute =
                new ProductAttribute(product, attribute);
        productAttributeRepository.save(productAttribute);
        Price price = new Price(priceResponse);
        price.setProductAttribute(productAttribute);
        productAttribute.getPrices().add(price);

        priceRepository.save(price);
        productAttributeRepository.save(productAttribute);
        usersProductAttributesRepository.save(new UsersProductAttributes(user,productAttribute));

        return "Successfully!!!";
    }

    private Category getCategory(String childName, String parentName){
        Category parent = categoryRepository.findByName(parentName);

        if (parent == null){
            parent = new Category();
            parent.setName(parentName);
            parent = categoryRepository.save(parent);
        }
        Category child = categoryRepository.findByNameAndParent(childName, parent);

        if (child == null){
            child = new Category();
            child.setName(childName);
            child.setParent(parent);
            child = categoryRepository.save(child);
        }

        return child;
    }

    private Product getProduct(ProductResponseDTO response){
        Product product = productRepository.findByName(response.getName());
        if (product == null) {
            product = new Product(response);
            productRepository.save(product);
            return product;
        }
        return product;
    }

    private Attribute getAttribute(AttributeResponseDTO attributeResponse){
        Attribute attribute = attributeRepository.findAttribute(attributeResponse.getSize(),
                attributeResponse.getColor(), attributeResponse.getBrand());
        if (attribute == null) {
            attribute = new Attribute();
            attribute.setColor(attributeResponse.getColor());
            attribute.setSize(attributeResponse.getSize());
            attribute.setBrand(attributeResponse.getBrand());
            attributeRepository.save(attribute);
            return attribute;
        }
        return attribute;
    }

    public void changePrice(PriceResponseDTO priceResponse, Long productAttributeId) {
        ProductAttribute productAttribute = productAttributeRepository.findById(productAttributeId)
                .orElseThrow(() -> new RuntimeException("Product attribute not found"));
        productAttribute.getPrices()
                .stream()
                .filter(Price::getActive)
                .findFirst()
                .ifPresent(price -> price.setActive(false));


        Price price = new Price(priceResponse);
        price.setProductAttribute(productAttribute);
        priceRepository.save(price);
        productAttribute.getPrices().add(price);

    }

    public List<ProductAttributeModel> getProductAttributeByProductId(Long productId) {
        List<ProductAttributeProjection> allByProductId = productAttributeRepository.getAllByProductId(productId);
        return allByProductId.stream().map(ProductAttributeModel::map).toList();

    }



//    public List<CategoryResponseDTO> getAllCategories() {
//        categoryRepository.getParent().stream()
//    }

    public List<ProductAttributeModel> getAllByCategoryId(Long categoryId){
        List<ProductAttributeProjection> allByCategoryId =
                productAttributeRepository.getAllByCategoryId(categoryId);
        return allByCategoryId.stream().map(ProductAttributeModel::map).toList();
    }

    public List<ProductAttributeModel> search(String keyword) {
        List<ProductAttributeProjection> search = productAttributeRepository.search(keyword);
        return search.stream().map(ProductAttributeModel::map).toList();
    }
}
