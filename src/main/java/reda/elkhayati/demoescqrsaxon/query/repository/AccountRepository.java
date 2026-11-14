package reda.elkhayati.demoescqrsaxon.query.repository;

import reda.elkhayati.demoescqrsaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
