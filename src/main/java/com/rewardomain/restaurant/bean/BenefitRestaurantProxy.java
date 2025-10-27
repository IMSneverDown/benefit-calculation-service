package com.rewardomain.restaurant.bean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient("benefit-restaurant-service")
public interface BenefitRestaurantProxy {
    @GetMapping("/benefit-restaurant/merchants/{merchant_number}")
    public BenefitRestaurantDetails getBenefitRestaurantDetails(@PathVariable("merchant_number") long number);
}
