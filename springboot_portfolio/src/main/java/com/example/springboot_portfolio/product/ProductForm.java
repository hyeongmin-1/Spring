package com.example.springboot_portfolio.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductForm {
    @NotEmpty(message = "이름은 필수 항목입니다.")
    @Size(max = 200)
    private String name;

    @NotNull(message = "가격은 필수 항목입니다.")
    @Min(value = 0 , message = "가격은 0원 이상이어야 합니다.")
    private Integer price;

    @NotEmpty(message = "소개는 필수 항목입니다")
    private String description;
}
