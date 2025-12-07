package al.infnet.edu.br.DR3_TP1_users_API.config;

import al.infnet.edu.br.DR3_TP1_users_API.model.User;
import al.infnet.edu.br.DR3_TP1_users_API.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User(null, "Carlos", "carlos@mail.com", "21988881111", "Av. Brasil, 100"));
            userRepository.save(new User(null, "Ana", "ana@mail.com", "21988882222", "Rua das Flores, 50"));
            userRepository.save(new User(null, "Lucas", "lucas@mail.com", "21988883333", "Rua 7, 200"));
        }
    }
}
