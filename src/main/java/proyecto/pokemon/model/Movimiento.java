package proyecto.pokemon.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "movimientos")
@AllArgsConstructor
@NoArgsConstructor

public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id_movimiento;

    @NotBlank(message = "el nombre no puede estar vacio")
    @Size(max = 20, message = "el nombre no puede superar los 20 caracteres")
    @Column(nullable = false)
    private String nombre_movimiento;

    @NotBlank(message = "la descripcion no puede estar vacia")
    @Size(max = 1500, message = "la descripcion del movimiento no puede superar los 1000 caracteres")
    @Column(nullable = false)
    private String descripcion_movimiento;

    @NotNull(message = "la categoria es obligatoria")
    @Column(nullable = false)
    private int categoria_movimiento;

    @Positive(message = "la potencia debe ser positiva")
    @Column(nullable = false)
    private double potencia_movimiento;

    @Positive(message = "la precision debe ser positiva")
    @Column(nullable = false)
    private double precision_movimiento;
    
    @ManyToOne
    @JoinColumn(name = "id_tipo", nullable = false)
    private Tipo tipo;
}
