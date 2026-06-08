package com.example.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.Cart;
import com.example.Repo.CartRepo;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepository;

    public Cart addToCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public List<Cart> getAllCartItems() {
        return cartRepository.findAll();
    }

    public Cart getCartItemById(Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart Item Not Found"));
    }

    public Cart updateCartItem(Long id, Cart cart) {

        Cart existingCart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

        existingCart.setQuantity(cart.getQuantity());
        existingCart.setUser(cart.getUser());
        existingCart.setProduct(cart.getProduct());

        return cartRepository.save(existingCart);
    }

    public String removeFromCart(Long id) {

        Cart existingCart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

        cartRepository.delete(existingCart);

        return "Cart Item Deleted Successfully";
    }
}