package com.venilson.metodo_de_ciclos.ciclos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Ciclo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal valorInicial;
    private BigDecimal valorAtual;
    private BigDecimal objetivoCiclo;
    private BigDecimal lucroObtido;
    private BigDecimal valorSacado;
    @Enumerated(EnumType.STRING)
    private StatusCiclo status;
    private LocalDateTime dataInicialCiclo = LocalDateTime.now();
}
