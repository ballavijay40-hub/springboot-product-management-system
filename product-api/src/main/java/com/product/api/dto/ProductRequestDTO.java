package com.product.api.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO {


    @NotBlank(message = "Product name cannot be blank")
    private  String name;


    @Positive(message="Product price must be greater than 0")
    private Double price;

    @NotBlank
    private String description;

//    public ProductRequestDTO(String name,Double Price,String description){
//        this.name=name;
//        this.price=price;
//        this.description=description;
//    }
//
//    public ProductRequestDTO(){}

//    //getters
//    public String getName(){ return name;}
//    public Double getPrice(){return price;}
//    public String getDescription(){return description;}


//    //setters
//    public void setName(String name) {
//        this.name=name;
//    }
//
//    public void setPrice(Double price){
//        this.price=price;
//    }
//
//    public void setDescription(String description){
//        this.description=description;
//    }


}
