package com.Stream;
//Given a list of Transaction objects (where each Transaction has properties: id, amount, currency, and status), write a method using the Stream API to return a map where the key is the currency, and the value is the total sum of amount for transactions that have the status "COMPLETED". Ignore transactions with other statuses.
//public class Transaction {
//    private int id;
//    private BigDecimal amount;
//    private String currency;
//    private String status;
//}
//
//expected output:

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//// {"EUR": 300.75, "INR":250.50 } [total amount should be in BigDecimal]
public class Transactions {
    public static void main(String[] args) {
        List<Transaction> transactionList=
                List.of(new Transaction(1,new BigDecimal("100.50"), "USD", "COMPLETED"),

                new Transaction(2, new BigDecimal("200.00"), "EUR", "PENDING"),

                new Transaction(3, new BigDecimal("50.00"), "USD", "COMPLETED"),

                new Transaction(4, new BigDecimal("300.75"), "EUR", "COMPLETED"));

        Map<String,BigDecimal> filteredMap = transactionList.stream()
                .filter(t -> t.status().equals("COMPLETED"))
                .collect(Collectors.groupingBy(Transaction::currency, Collectors.mapping(Transaction::amount,
                        Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
        filteredMap.forEach((currency,amount)->System.out.println(currency+" "+amount));

        //Using toMap()-- Important to add the merge function to handle duplicate keys (currencies) by summing their amounts.
        Map<String, BigDecimal> map = transactionList.stream().
                filter(t -> t.status.equals("COMPLETED"))
                .collect(Collectors.toMap(Transaction::currency, Transaction::amount, BigDecimal::add));

        map.forEach((currency,amount)->System.out.println(currency+" "+amount));

    }
    record Transaction(int id, BigDecimal amount, String currency, String status){
    }
}