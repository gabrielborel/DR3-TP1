package al.infnet.edu.br.DR3_TP1_orders_API.config;

import al.infnet.edu.br.DR3_TP1_orders_API.model.Order;
import al.infnet.edu.br.DR3_TP1_orders_API.model.OrderStatus;
import al.infnet.edu.br.DR3_TP1_orders_API.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final OrderRepository orderRepository;

    @Override
    public void run(String... args) {
        if (orderRepository.count() == 0) {
            orderRepository.save(new Order(null, 1L, "Camiseta", 2, new BigDecimal("79.90"), LocalDateTime.now(), OrderStatus.PENDING));
            orderRepository.save(new Order(null, 1L, "Tênis", 1, new BigDecimal("199.90"), LocalDateTime.now().minusDays(1), OrderStatus.CONFIRMED));
            orderRepository.save(new Order(null, 2L, "Mochila", 1, new BigDecimal("120.00"), LocalDateTime.now().minusDays(3), OrderStatus.DELIVERED));
        }
    }
}
