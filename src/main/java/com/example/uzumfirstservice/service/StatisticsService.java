package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.User;
import com.example.uzumfirstservice.projections.StatisticProjection;
import com.example.uzumfirstservice.repo.ProductAttributeRepository;
import com.example.uzumfirstservice.repo.UserRepository;
import com.example.uzumfirstservice.security.MyUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final ProductAttributeRepository productAttributeRepository;
    private final UserRepository userRepository;

    public List<StatisticProjection> getStatisticsOfProduct(MyUserDetails userDetails,
                                                            Long productAttributeId){

        User user = userRepository.findUserByEmail(userDetails.getUsername());
        if (user.getRole().toString().equals("ORGANIZATION")) {
            return productAttributeRepository.getStatisticOfProduct(user.getId(), productAttributeId);
        }
        return  productAttributeRepository.getStatisticOfProduct(null, productAttributeId);
    }
}
