package com.prerna.airbnb.strategy;



import com.prerna.airbnb.entity.Inventory;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
