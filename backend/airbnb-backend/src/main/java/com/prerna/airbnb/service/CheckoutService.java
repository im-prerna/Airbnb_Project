package com.prerna.airbnb.service;


import com.prerna.airbnb.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);

}
