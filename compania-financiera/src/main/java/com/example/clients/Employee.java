package com.example.clients;

import com.example.Asset;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Employee extends Client {
    private final List<Asset> registeredAssets;
    private int childrenCount;
    private double discountPercentagePerChildren;

    public Employee(String name, int childrenCount) {
        super(name);
        this.registeredAssets = new ArrayList<>();
        this.childrenCount = childrenCount;
        this.discountPercentagePerChildren = 0.1;
    }

    public void registerAsset(Asset asset) {
        this.registeredAssets.add(asset);
    }

    public void registerAssets(List<Asset> assets) {
        this.registeredAssets.addAll(assets);
    }

    public double getTotalAmountOfRegisteredAssets() {
        return registeredAssets.stream().mapToDouble(Asset::getValue).sum();
    }

    @Override
    public double getMaximumLoanAmount() {
        return getTotalAmountOfRegisteredAssets() * (1 - childrenCount * discountPercentagePerChildren);
    }
}
