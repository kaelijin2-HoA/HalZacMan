package com.halo.shop.order;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){this.service=service;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public ShopOrder create(@Valid @RequestBody OrderRequest request){return service.create(request);}
    @GetMapping("/{number}") public ShopOrder find(@PathVariable String number){return service.find(number);}
}
