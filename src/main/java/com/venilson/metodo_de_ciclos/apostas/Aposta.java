package com.venilson.metodo_de_ciclos.apostas;

import com.venilson.metodo_de_ciclos.ciclos.Ciclo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class Aposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String timeCasa;
    private String timeFora;
    private String campeonato;
    private String metodo;
    private BigDecimal valorApostado;
    private BigDecimal lucroPerda;

    @Enumerated(EnumType.STRING)
    private ResultadoEnum resultado;

    private LocalDateTime dataAposta = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "ciclo_id", nullable = false)
    private Ciclo ciclo;

}