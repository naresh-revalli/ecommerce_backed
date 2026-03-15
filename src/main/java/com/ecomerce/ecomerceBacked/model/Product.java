package com.ecomerce.ecomerceBacked.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private double price;
    private  int stock;
    private  String imageUrl;
    //many products belong to one category
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name ="category_id")
    private Category category;
    //@ManyToOne → Each product belongs to one category.
    //@JoinColumn(name = "category_id") → Creates a foreign key in product table linking to category.


}
