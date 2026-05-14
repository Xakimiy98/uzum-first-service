package com.example.uzumfirstservice.controller;

import com.example.uzumfirstservice.projections.StatisticProjection;
import com.example.uzumfirstservice.security.MyUserDetails;
import com.example.uzumfirstservice.service.StatisticsService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("statistic")
@PreAuthorize("hasAnyRole('ADMIN', 'ORGANIZATION')")
@RequiredArgsConstructor
public class StatisticsController {

    private final StatisticsService statisticsService;


    @GetMapping("/statistic-of-product")
    public List<StatisticProjection> getStatisticsOfProduct(
            @AuthenticationPrincipal() MyUserDetails userDetails,
            @RequestParam Long productAttributeId){
        return statisticsService.getStatisticsOfProduct(userDetails, productAttributeId);
    }


}
