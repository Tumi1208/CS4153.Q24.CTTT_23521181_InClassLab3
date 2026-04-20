package com.example.lab3.ownapi;

import java.util.List;

public class DummyProductResponse {
    private List<DummyProduct> products;
    private int total;
    private int skip;
    private int limit;

    public List<DummyProduct> getProducts() {
        return products;
    }

    public int getTotal() {
        return total;
    }

    public int getSkip() {
        return skip;
    }

    public int getLimit() {
        return limit;
    }
}
