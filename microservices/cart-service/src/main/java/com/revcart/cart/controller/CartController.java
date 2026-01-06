package com.revcart.cart.controller;

import com.revcart.cart.exception.CartNotFoundException;
import com.revcart.cart.exception.InvalidCartOperationException;
import com.revcart.cart.model.CartItem;
import com.revcart.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @GetMapping("/{sessionId}")
    public List<CartItem> getCart(@PathVariable String sessionId) {
        return cartService.getCartItems(sessionId);
    }
    
    @PostMapping("/{sessionId}/add")
    public CartItem addToCart(@PathVariable String sessionId, @RequestBody CartItem item) {
        if (item.getQuantity() <= 0) {
            throw new InvalidCartOperationException("Quantity must be greater than 0");
        }
        if (item.getProductId() == null) {
            throw new InvalidCartOperationException("Product ID is required");
        }
        return cartService.addToCart(sessionId, item.getProductId(), 
                item.getProductName(), item.getPrice(), item.getQuantity());
    }
    
    @DeleteMapping("/item/{itemId}")
    public void removeFromCart(@PathVariable String itemId) {
        cartService.removeFromCart(itemId);
    }
    
    @DeleteMapping("/{sessionId}/clear")
    public void clearCart(@PathVariable String sessionId) {
        cartService.clearCart(sessionId);
    }
    
    @GetMapping("/{sessionId}/total")
    public Double getCartTotal(@PathVariable String sessionId) {
        return cartService.getCartTotal(sessionId);
    }
}