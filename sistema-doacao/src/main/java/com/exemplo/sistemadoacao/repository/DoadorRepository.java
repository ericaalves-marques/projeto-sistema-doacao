import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoadorRepository extends JpaRepository<Doador, Long> {
    // Podemos criar métodos customizados se necessário, por enquanto CRUD básico já funciona
}
