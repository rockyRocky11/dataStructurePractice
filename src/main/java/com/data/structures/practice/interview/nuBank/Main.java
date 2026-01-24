package com.data.structures.practice.interview.nuBank;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        List<String> inputList = new ArrayList<>();

        //Keep reading until empty line
        while(true){
            String inputLine = br.readLine();
            if(inputLine == null || inputLine.isEmpty()){
                break;
            }
            inputList.add(inputLine);
        }

        for (String s: inputList){
            List<StockOperations> operationsList = objectMapper.readValue(s, new TypeReference<List<StockOperations>>() {
            });
            CalculateTax calculateTax = new CalculateTax();
            List<TaxResponse> responsesList =calculateTax.getTax(operationsList);
            System.out.println(responsesList.toString());
        }
    }
}

