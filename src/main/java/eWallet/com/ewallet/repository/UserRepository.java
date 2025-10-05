package eWallet.com.ewallet.repository;

import eWallet.com.ewallet.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
