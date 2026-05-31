package com.cloud_kitchen.taco_cloud.dtos;

import com.cloud_kitchen.taco_cloud.models.Taco;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateTacoRequestDto {

    @NotNull(message = "Please give your Taco a name")
    @Size(min = 2, max = 100, message = "Name must be 4 to 100 characters long")
    private String name;

    @Size(min = 1, message = "You must at least choose the kind of wrap!")
    private List<String> ingredients;

}
