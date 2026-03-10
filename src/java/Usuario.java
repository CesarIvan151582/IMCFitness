
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author m2_iv
 */
@Entity
@Table(name="usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_usuario;

    @Column(nullable=false, length=100)
    private String nombre_completo;

    @Column(unique=true, nullable=false, length=50)
    private String nombre_usuario;

    @Column(nullable=false)
    private int edad;

    @Column(nullable=false, length=1)
    private char sexo;

    @Column(unique=true, nullable=false, length=100)
    private String email;

    @Column(nullable=false, length=255)
    private String password;

    @Column(nullable=false)
    private double estatura;

    // Métodos del diagrama
    public void registrar() {
        // lógica de registro
    }

    public boolean iniciarSesion(String usuario, String password) {
        return this.nombre_usuario.equals(usuario) && this.password.equals(password);
    }

    // Getters y setters   
}
