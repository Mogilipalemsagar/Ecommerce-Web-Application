package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Model.Cart;
import com.example.Service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    @GetMapping
    public List<Cart> getAllCartItems() {
        return cartService.getAllCartItems();
    }

    @GetMapping("/{id}")
    public Cart getCartItemById(@PathVariable Long id) {
        return cartService.getCartItemById(id);
    }

    @PutMapping("/{id}")
    public Cart updateCartItem(@PathVariable Long id,
                               @RequestBody Cart cart) {
        return cartService.updateCartItem(id, cart);
    }

    @DeleteMapping("/{id}")
    public String removeFromCart(@PathVariable Long id) {
        return cartService.removeFromCart(id);
    }
}