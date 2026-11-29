package dobackaofront.emagrece.repository;

import dobackaofront.emagrece.entity.Aluna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunaRepository extends JpaRepository<Aluna, Long> {
}
