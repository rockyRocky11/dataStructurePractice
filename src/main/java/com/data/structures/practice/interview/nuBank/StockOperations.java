package com.data.structures.practice.interview.nuBank;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StockOperations {
    @JsonProperty("operation")
    String operation;
    @JsonProperty("unit-cost")
    double unitCost;
    @JsonProperty("quantity")
    long quantity;
}
