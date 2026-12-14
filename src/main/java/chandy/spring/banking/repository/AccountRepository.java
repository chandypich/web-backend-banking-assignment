package chandy.spring.banking.repository;

import chandy.spring.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {

    Optional<Account> findById(Integer id);

    boolean existsByAccountName(String accountName);

    boolean existsByAccountNameAndIdNot(String accountName, Integer id);

}