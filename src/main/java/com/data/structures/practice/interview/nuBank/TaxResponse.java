package com.data.structures.practice.interview.nuBank;

public class TaxResponse {
    double tax;
    public TaxResponse(double tax){
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "{" +
                "tax=" + tax +
                '}';
    }
}
