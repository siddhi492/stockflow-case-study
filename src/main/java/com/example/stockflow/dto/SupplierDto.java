package com.example.stockflow.dto;

public class SupplierDto {

    private Long id;
    private String name;
    private String contactEmail;

    public SupplierDto(Long id, String name, String contactEmail) {
        this.id = id;
        this.name = name;
        this.contactEmail = contactEmail;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }
}