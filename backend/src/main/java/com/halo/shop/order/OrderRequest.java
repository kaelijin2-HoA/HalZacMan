package com.halo.shop.order;

import javax.validation.Valid;
import javax.validation.constraints.*;
import java.util.List;

public class OrderRequest {
    @NotBlank @Size(max=100) public String customerName;
    @NotBlank @Email @Size(max=200) public String email;
    @NotBlank @Size(max=500) public String address;
    @NotEmpty public List<@Valid Item> items;
    public static class Item { @NotNull @Positive public Long productId; @Min(1) @Max(99) public int quantity; }
}
