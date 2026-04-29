package proyecto.pokemon.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import proyecto.pokemon.model.Habilidad;
import proyecto.pokemon.model.Movimiento;
import proyecto.pokemon.model.ObjetoCombate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PokemonRequestDTO {

    private long num_pokedex;

    @NotBlank(message = "el nombre del pokemon no puede estar vacio")
    private String nombre_pokemon;

    private ObjetoCombate objeto;

    @NotNull(message = "la habilidad no puede estar vacia")
    private Habilidad habilidad;

    @NotNull(message = "el pokemon debe tener al menos un movimiento")
    @Size(max = 4, message = "el pokemon no puede tener mas de 4 movimienttos no puede ser mayor a 4")
    private List<Movimiento> movimientos;
}
