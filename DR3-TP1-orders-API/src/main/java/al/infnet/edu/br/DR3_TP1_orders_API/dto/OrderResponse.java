package al.infnet.edu.br.DR3_TP1_orders_API.dto;

import al.infnet.edu.br.DR3_TP1_orders_API.model.Order;
import al.infnet.edu.br.DR3_TP1_orders_API.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private UserDTO user;

    public static OrderResponse of(Order order, UserDTO user) {
        return new OrderResponse(
                order.getId(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getOrderDate(),
                order.getStatus(),
                user
        );
    }
}
