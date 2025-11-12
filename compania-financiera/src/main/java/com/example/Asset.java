package com.example;

import lombok.Getter;

@Getter
public class Asset {
    private final String name;
    private final double value;

    public Asset(String name, double value) {
        this.name = name;
        this.value = value;
    }

}
