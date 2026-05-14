package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.*;
import com.example.uzumfirstservice.enums.CardRole;
import com.example.uzumfirstservice.exceptions.InsufficientBalanceException;
import com.example.uzumfirstservice.repo.*;
import com.example.uzumfirstservice.security.MyUserDetails;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ProductAttributeRepository productAttributeRepository;
    private final UsersProductAttributesRepository upRepository;

    @Transactional
    public String buyProduct(MyUserDetails userDetails,
                             Long productAttributeId,
                             Integer countOfProduct){

        User buyer = userRepository.findUserByEmail(
                userDetails.getUsername());
        ProductAttribute productAttribute = productAttributeRepository.findById(productAttributeId)
                .orElseThrow(() -> new RuntimeException("ProductAttribute not found"));

        User seller = userRepository.findById(
                upRepository.getUserIdByProductAttributeId(productAttributeId)
                ).orElseThrow(()-> new RuntimeException("User not found"));

        Product product = productAttribute.getProduct();

        Price price = productAttribute.getPrices()
                .stream()
                .filter(Price::getActive)
                .findFirst()
                .orElseThrow();

        Double totalPrice = price.getPrice() * countOfProduct;

        Card buyerCard = buyer.getCards().stream()
                .filter(c -> c.getRole().equals(CardRole.TOPAY))
                .filter(c -> c.getBalance() > totalPrice)
                .findFirst().orElseThrow(
                        () -> new InsufficientBalanceException(
                                "Insufficient balance"
                        ));
        Card sellerCard = seller.getCards().stream()
                .filter(c -> c.getRole().equals(CardRole.FROMPAY))
                .findFirst().orElseThrow(
                        () -> new InsufficientBalanceException(
                                "Card not found"));


        if (product.getCountOfProduct()>= countOfProduct) {

            Order order = new Order();
            order.setProductAttribute(productAttribute);
            order.setUser(buyer);
            order.setPrice(price.getPrice());
            order.setCount(countOfProduct);
            order.setTimeOfOrder(LocalDateTime.now());
            order.setCurrency(price.getCurrency());
            buyerCard.setBalance(buyerCard.getBalance() - totalPrice);
            sellerCard.setBalance(sellerCard.getBalance() + totalPrice);
            orderRepository.save(order);
            product.setCountOfProduct(
                    product.getCountOfProduct()-countOfProduct
            );
            productRepository.save(product);



            return "Paid";
        }
        return "Count of product insufficient";
    }
}
