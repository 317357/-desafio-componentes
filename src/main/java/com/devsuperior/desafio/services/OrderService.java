package com.devsuperior.desafio.services;

import org.springframework.stereotype.Service;

import com.devsuperior.desafio.entities.Order;

@Service
public class OrderService {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {

        double discountValue =
                order.getBasic() * order.getDiscount() / 100.0;

        double priceWithDiscount =
                order.getBasic() - discountValue;

        double shipping =
                shippingService.shipment(order);

        return priceWithDiscount + shipping;
    }
}