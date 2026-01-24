package com.data.structures.practice.interview.nuBank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CalculateTax {
    List<TaxResponse> output = new ArrayList<>();

    private BigDecimal quantity = BigDecimal.valueOf(0.00);

    private BigDecimal profit = BigDecimal.valueOf(0.00);

    private BigDecimal loss = BigDecimal.valueOf(0.00);

    private BigDecimal weightedAverage = BigDecimal.valueOf(0.00);

    private static final BigDecimal MIN_COST_REQ = BigDecimal.valueOf(20000.00);


    public List<TaxResponse> getTax(List<StockOperations> input) {

        if (input == null || input.isEmpty()) return new ArrayList<>();
        input.forEach(arr -> {
            TaxResponse tax = new TaxResponse(0.00);
            BigDecimal price = BigDecimal.valueOf(arr.unitCost);
            BigDecimal qty = BigDecimal.valueOf(arr.quantity);
            if (arr != null && arr.operation != null & arr.operation.equalsIgnoreCase("buy")) {
                processBuy(price, qty);
            } else if (arr != null && arr.operation != null & arr.operation.equalsIgnoreCase("sell")) {

                tax.tax = processSell(price, qty);
            }
            output.add(tax);
        });
        return output;
    }

    private void processBuy(BigDecimal price, BigDecimal qty) {
        weightedAverage = quantity.multiply(weightedAverage).add(qty.multiply(price)).divide(quantity.add(qty));
        quantity = quantity.add(qty);
    }

    private double processSell(BigDecimal price, BigDecimal qty) {
        BigDecimal tax = BigDecimal.valueOf(0.00);
        BigDecimal totalAmount = qty.multiply(price);
        BigDecimal originalCost = qty.multiply(weightedAverage);
        if (totalAmount.compareTo(originalCost) > 0) {
            //profit
            if (totalAmount.compareTo(MIN_COST_REQ) > 0) {
                //subtract any accumulated loss
                profit = totalAmount.subtract(originalCost);
                if (profit.compareTo(loss) > 0) {
                    profit = profit.subtract(loss);
                    loss = BigDecimal.valueOf(0.00);
                    tax = round(profit.multiply(BigDecimal.valueOf(0.2)));
                } else {
                    loss = loss.subtract(profit);
                }
            }

        } else if (totalAmount.compareTo(originalCost) < 0) {
            //loss
            loss = loss.add(originalCost.subtract(totalAmount));
        }
        quantity = quantity.subtract(qty);
        profit = BigDecimal.valueOf(0.00);
        return tax.doubleValue();
    }

    public void clear() {
        output = new ArrayList<>();

        quantity = BigDecimal.valueOf(0.00);

        profit = BigDecimal.valueOf(0.00);

        loss = BigDecimal.valueOf(0.00);

        weightedAverage = BigDecimal.valueOf(0.00);
    }

    private static BigDecimal round(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }
}
