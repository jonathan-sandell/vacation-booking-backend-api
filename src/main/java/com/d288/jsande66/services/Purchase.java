package com.d288.jsande66.services;

import com.d288.jsande66.entities.Cart;
import com.d288.jsande66.entities.CartItem;
import com.d288.jsande66.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems = new HashSet<>();
}
