package proyecto.pokemon.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "tipo")
@AllArgsConstructor
@NoArgsConstructor

public class Tipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id_tipo;

    @NotBlank(message = "el nombre no puede estar vacio")
    @Size(max = 20, message = "el nombre no puede superar los 20 caracteres")
    @Column(nullable = false)
    private String nombre_tipo;

    @NotBlank(message = "la descripcion no puede estar vacia")
    @Size(max = 1000, message = "la descripcion del tipo no puede superar los 1000 caracteres")
    @Column(nullable = false)
    private String descripcion_tipo;


}
