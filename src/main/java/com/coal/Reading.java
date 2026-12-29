package com.coal;
import jakarta.persistence.*;
@Entity
public class Reading {
    @Id @GeneratedValue public Long id;
    public String mine;
    public double methane;      // %
    public double co;           // ppm
    public double dust;         // mg/m3
    public double temperature;  // Celsius
    public double risk;         // 0-100
}
