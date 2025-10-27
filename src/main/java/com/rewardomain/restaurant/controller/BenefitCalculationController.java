package com.rewardomain.restaurant.controller;
import com.rewardomain.restaurant.bean.BenefitRestaurant;
import com.rewardomain.restaurant.bean.BenefitRestaurantDetails;
import com.rewardomain.restaurant.bean.BenefitRestaurantProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BenefitCalculationController {
   @Autowired
    private BenefitRestaurantProxy proxy;
    @Autowired
    private Environment environment;

    @GetMapping("/benefit-calculation/{merchant_number}/{dining_amount}")
    public ResponseEntity<BenefitRestaurant> getBenefitAmountFeign(
            @PathVariable("merchant_number") long number,
            @PathVariable("dining_amount") double amount) {
        String port = environment.getProperty("local.server.port");

        BenefitRestaurantDetails benefitRestaurantDetails = proxy.getBenefitRestaurantDetails(number);
        String executionChain = "calculation-service instance: " + port + " == invoked => " + benefitRestaurantDetails.getExecutionChain();
        benefitRestaurantDetails.setExecutionChain(executionChain);

        return new ResponseEntity<BenefitRestaurant>
                (new BenefitRestaurant(amount, benefitRestaurantDetails.getPercentage(),executionChain),
                        HttpStatusCode.valueOf(200));
    }

}
