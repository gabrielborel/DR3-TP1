package al.infnet.edu.br.DR3_TP1_orders_API.service;

import al.infnet.edu.br.DR3_TP1_orders_API.client.UserClient;
import al.infnet.edu.br.DR3_TP1_orders_API.dto.CreateOrderDTO;
import al.infnet.edu.br.DR3_TP1_orders_API.dto.OrderResponse;
import al.infnet.edu.br.DR3_TP1_orders_API.dto.UserDTO;
import al.infnet.edu.br.DR3_TP1_orders_API.model.Order;
import al.infnet.edu.br.DR3_TP1_orders_API.model.OrderStatus;
import al.infnet.edu.br.DR3_TP1_orders_API.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository repository;
    private final UserClient userClient;

    public List<OrderResponse> findAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<OrderResponse> findById(Long id) {
        return repository.findById(id).map(this::toResponse);
    }

    public List<OrderResponse> findByUser(Long userId) {
        return repository.findByUserId(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse create(CreateOrderDTO dto) {
        UserDTO user = fetchUser(dto.getUserId());
        if (user == null) {
            throw new RuntimeException("Usuário não encontrado: " + dto.getUserId());
        }

        Order order = new Order();
        order.setUserId(dto.getUserId());
        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setPrice(dto.getPrice());

        Order saved = repository.save(order);
        log.info("Pedido {} criado para usuário {}", saved.getId(), user.getName());
        
        return OrderResponse.of(saved, user);
    }

    public Optional<OrderResponse> updateStatus(Long id, OrderStatus status) {
        return repository.findById(id)
                .map(order -> {
                    order.setStatus(status);
                    return toResponse(repository.save(order));
                });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private OrderResponse toResponse(Order order) {
        UserDTO user = fetchUser(order.getUserId());
        return OrderResponse.of(order, user);
    }

    private UserDTO fetchUser(Long userId) {
        try {
            return userClient.getById(userId);
        } catch (FeignException.NotFound e) {
            return null;
        } catch (Exception e) {
            log.error("Erro ao buscar usuário: {}", e.getMessage());
            return null;
        }
    }
}
