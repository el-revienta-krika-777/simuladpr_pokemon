package proyecto.pokemon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import proyecto.pokemon.model.Pokemon;


public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    

}
