package Access.example.access;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessorRepo extends JpaRepository<Accessor,Integer> {
    public Accessor findByEmail(String Name);
}
