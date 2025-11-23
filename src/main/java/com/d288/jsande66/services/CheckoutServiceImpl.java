package com.d288.jsande66.services;

import com.d288.jsande66.dao.CartRepository;
import com.d288.jsande66.entities.Cart;
import com.d288.jsande66.entities.CartItem;
import com.d288.jsande66.entities.Customer;
import com.d288.jsande66.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    private CartRepository cartRepository;

    @Autowired
    public CheckoutServiceImpl(CartRepository cartRepository) {

        this.cartRepository = cartRepository;
    }
    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Cart cart = purchase.getCart();
        cart.setStatus(StatusType.ordered);

        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        String errorMessage = "Cart cannot be empty.";

        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(cartItem -> cart.add(cartItem));

        Customer customer = purchase.getCustomer();
        customer.add(cart);

        cartRepository.save(cart);

        if ((cart == null) && (cartItems == null) && (cartItems.isEmpty()) ) {

            return new PurchaseResponse(errorMessage);

        }
        else {
            return new PurchaseResponse(orderTrackingNumber);
        }
    }

    private String generateOrderTrackingNumber() {

        return UUID.randomUUID().toString();
    }
}
