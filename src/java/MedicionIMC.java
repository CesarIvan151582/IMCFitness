
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Date;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author m2_iv
 */
@Entity
@Table(name="medicion")
public class MedicionIMC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_medicion;

    @ManyToOne
    @JoinColumn(name="id_usuario", nullable=false)
    private Usuario usuario;

    @Column(nullable=false)
    private Date fecha;

    @Column(nullable=false)
    private double peso;

    @Column(nullable=false)
    private double estatura;

    @Column(nullable=false)
    private double resultado_imc;

    @Column(nullable=false, length=50)
    private String clasificacion;

    // Métodos del diagrama
    public double calcularIMC() {
        return peso / (estatura * estatura);
    }

    public String obtenerClasificacion() {
        double imc = calcularIMC();
        if(imc < 18.5) return "Bajo peso";
        else if(imc < 25) return "Peso saludable";
        else if(imc < 30) return "Sobrepeso";
        else if(imc < 35) return "Obesidad clase I";
        else if(imc < 40) return "Obesidad clase II";
        else return "Obesidad clase III";
    }

    // Getters y setters
}

    
    

