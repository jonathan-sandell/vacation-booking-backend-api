package com.d288.jsande66.services;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class PurchaseResponse {

    @NonNull
    private String orderTrackingNumber;

    public PurchaseResponse(String orderTrackingNumber) {

    }
}
