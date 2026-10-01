package friendsofmine.m2.repositories;

import friendsofmine.m2.domain.Utilisateur;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends CrudRepository<Utilisateur, Long> {
    public Utilisateur findByEmail(String email);
}
