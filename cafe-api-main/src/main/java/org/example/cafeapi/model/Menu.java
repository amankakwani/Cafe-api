package org.example.cafeapi.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "Menu")
@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Menu {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private String name ;
    private String Description;

    @Column(nullable = false)
    private double price;

    @ElementCollection
    @CollectionTable(
            name = "available_serving_size",
                joinColumns =  @JoinColumn(name = "menu_id")
    )
    @Column(nullable = false)
    private List<String> AvailableServingSize;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DrinkType drinkType;

    private int calories ;
}
