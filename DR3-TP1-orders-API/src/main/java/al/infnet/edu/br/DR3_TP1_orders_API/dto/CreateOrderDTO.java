package al.infnet.edu.br.DR3_TP1_orders_API.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreateOrderDTO {
    private Long userId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
}
