package al.infnet.edu.br.DR3_TP1_orders_API.client;

import al.infnet.edu.br.DR3_TP1_orders_API.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "users-api", url = "${users.api.url}")
public interface UserClient {

    @GetMapping("/api/users/{id}")
    UserDTO getById(@PathVariable("id") Long id);
}
