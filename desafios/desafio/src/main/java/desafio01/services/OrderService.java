package desafio01.services;

import org.springframework.stereotype.Service;
import desafio01.entities.Order;

@Service  // NOTAÇÃO QUE REGISTRA COMO SERVIÇO DE SPRING
public class OrderService {

    private ShippingService shipping;

    public OrderService(ShippingService shipping) {
        this.shipping = shipping;
    }

    public double total(Order order) {
        return order.getBasic() - ( order.getBasic() * (order.getDiscount() / 100.0 )) + shipping.shipment(order);
    }
}
