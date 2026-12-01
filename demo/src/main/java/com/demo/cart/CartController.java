package com.demo.cart;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService){
        this.cartService =cartService;
    }

    @GetMapping
    public List<CartDto> findAll(){
        return cartService.findall();
    }

    @GetMapping("/{id}")
    public CartDto findById(@PathVariable Long id){
        return cartService.findById(id);
    }

    @PostMapping
    public ResponseEntity<CartDto> create(@Valid @RequestBody CartRequest request){
        CartDto cart = cartService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cart.id())
                .toUri();
        return ResponseEntity.created(location).body(cart);
    }

    @PutMapping("/{id}")
    public CartDto update(@PathVariable Long id, @Valid @RequestBody CartRequest request){
        return cartService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        cartService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
