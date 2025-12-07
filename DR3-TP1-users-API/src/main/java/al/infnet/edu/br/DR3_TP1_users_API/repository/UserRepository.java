package al.infnet.edu.br.DR3_TP1_users_API.repository;

import al.infnet.edu.br.DR3_TP1_users_API.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
