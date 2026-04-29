package proyecto.pokemon.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "pokemones")
@AllArgsConstructor
@NoArgsConstructor
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long num_pokedex;

    @NotBlank(message = "el nombre no puede estar vacio")
    @Size(max = 20, message = "el nombre no puede superar los 20 caracteres")
    @Column(nullable = false)
    private String nombre_pokemon;

    @NotBlank(message = "la descripcion no puede estar vacia")
    @Size(max = 1000, message = "la descripcion del pokemon no puede superar los 1000 caracteres")
    @Column(nullable = false)
    private String descripcion_pokemon;

    @NotNull(message = "la altura es obligatoria")
    @Positive(message = "la altura debe ser positiva")
    @Column(nullable = false)
    private double altura;

    @NotNull(message = "el peso es obligatorio")
    @Positive(message = "el peso debe ser positivo")
    @Column(nullable = false)
    private double peso;

    @NotNull(message = "el HP es obligatorio")
    @Positive(message = "el HP debe ser positivo")
    @Column(nullable = false)
    private double HP;

    @NotNull(message = "el ataque es obligatorio")
    @Positive(message = "el ataque debe ser positivo")
    @Column(nullable = false)
    private double ataque;
    
    @NotNull(message = "la defensa es obligatoria")
    @Positive(message = "la defensa debe ser positiva")
    @Column(nullable = false)
    private double defensa;

    @NotNull(message = "el ataque especial es obligatorio")
    @Positive(message = "el ataque especial debe ser positivo")
    @Column(nullable = false)
    private double ataque_especial;
    
    @NotNull(message = "la defensa especial es obligatoria")
    @Positive(message = "la defensa especial debe ser positiva")
    @Column(nullable = false)
    private double defensa_especial;

    @NotNull(message = "la velocidad es obligatoria")
    @Positive(message = "la velocidad debe ser positiva")
    @Column(nullable = false)
    private double velocidad;

    @NotNull(message = "el nivel es obligatorio")
    @Positive(message = "el nivel debe ser positivo")
    @Column(nullable = false)
    private double nivel;

    @ManyToOne
    @JoinColumn(name = "id_tipo", nullable = false)
    private Tipo tipo;

    @ManyToOne
    @JoinColumn(name = "id_habilidad", nullable = false)
    private Habilidad habilidad;

    @ManyToMany
    @JoinTable(
    name = "pokemon_movimientos",
    joinColumns = @JoinColumn(name = "num_pokedex"),
    inverseJoinColumns = @JoinColumn(name = "id_movimiento"))
    private List<Movimiento> movimientos;   
}
