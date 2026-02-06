package com.example.DanceStudio.model.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DanceClassDTO {
    private String name;
    private String style;
    private Double price;
    private Integer duration;
}



