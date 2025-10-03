package dev.otgon.Leaf_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RedeemRequestDto {

    private String token;
    private double fare;

}
