package al.infnet.edu.br.DR3_TP1_orders_API.repository;

import al.infnet.edu.br.DR3_TP1_orders_API.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
