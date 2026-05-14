package com.example.uzumfirstservice.controller;

import com.example.uzumfirstservice.security.MyUserDetails;
import com.example.uzumfirstservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/buy")
    public String buyProduct(@AuthenticationPrincipal MyUserDetails userDetails,
                             @RequestParam Long productAttributeId,
                             @RequestParam Integer countOfProduct){
        return orderService.buyProduct(userDetails,
                                        productAttributeId,
                                        countOfProduct);
    }
}
