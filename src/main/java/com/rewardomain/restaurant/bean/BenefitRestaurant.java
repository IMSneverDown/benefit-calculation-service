package com.rewardomain.restaurant.bean;
import com.fasterxml.jackson.annotation.JsonProperty;




public class BenefitRestaurant {
    @JsonProperty("benefit-amount")
    private double amount;

    @JsonProperty("execution-chain")
    private String executionChain;

    public BenefitRestaurant() {}

    public BenefitRestaurant(double diningAmount,double benefitPercentage,String executionChain) {
        this.setAmount(diningAmount * benefitPercentage * .01);
        this.setExecutionChain(executionChain);
    }


    public String getExecutionChain() {
        return executionChain;
    }

    public void setExecutionChain(String executionChain) {
        this.executionChain = executionChain;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }




}
