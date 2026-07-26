package com.gunjan.orderflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateProductRequestDTO {
    private String name;
    private double price;
    private String description;
    private UUID categoryId;
    private String imageURL;
}
