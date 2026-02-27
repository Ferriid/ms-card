package com.example.mscard.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardRequestDto {
    private String pan;
    private String cvv;
    private Double amount;
    private String password;
}
