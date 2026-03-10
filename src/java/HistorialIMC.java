
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author m2_iv
 */
public class HistorialIMC {
    private Usuario usuario;
    private List<MedicionIMC> listaMediciones = new ArrayList<>();

    public void agregarMedicion(MedicionIMC m) {
        listaMediciones.add(m);
    }

    public List<MedicionIMC> consultarHistorial() {
        return listaMediciones;
    }   
}
