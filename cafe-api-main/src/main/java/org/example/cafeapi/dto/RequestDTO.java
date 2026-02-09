package org.example.cafeapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.cafeapi.model.DrinkType;

import java.util.List;

public record RequestDTO(

        @NotBlank(message = "name must be not null")
        String name ,

        String Description,


        @NotNull(message  = "price cannot be  null")
        @Positive(message = "price cannot be less than 0")
        Double price,

        List<String> AvailableServingSize,

        @NotNull(message  = "Drinktye cannot be null")
        DrinkType drinkType,

        int calories



){
}
