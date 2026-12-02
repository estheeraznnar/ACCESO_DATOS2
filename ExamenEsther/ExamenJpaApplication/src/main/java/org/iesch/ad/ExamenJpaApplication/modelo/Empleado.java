package org.iesch.ad.ExamenJpaApplication.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String puesto;
    private double salario;


    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    //private Long departamento_Id = departamento.getId();
}
