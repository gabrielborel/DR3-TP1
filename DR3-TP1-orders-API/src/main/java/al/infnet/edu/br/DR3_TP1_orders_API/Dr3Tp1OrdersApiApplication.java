package al.infnet.edu.br.DR3_TP1_orders_API;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Dr3Tp1OrdersApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Dr3Tp1OrdersApiApplication.class, args);
	}

}
