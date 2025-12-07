package al.infnet.edu.br.DR3_TP1_orders_API.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
}
