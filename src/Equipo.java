import java.util.ArrayList;
import java.util.List;

public class Equipo {

    private String nombreEquipo;
    private String pais;
    private static int tiempoTotalEquipo;
    private List<Ciclista> ciclistas = new ArrayList<>();

    protected String getNombreEquipo() {
        return this.nombreEquipo;
    }

    protected void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    protected String getPais() {
        return this.pais;
    }

    protected void setPais(String pais) {
        this.pais = pais;
    }

    protected int getTiempoTotalEquipo() {
        return tiempoTotalEquipo;
    }

    protected void setTiempoTotalEquipo(int tiempo) {
        this.tiempoTotalEquipo = tiempo;
    }

    protected void añadirCiclista(Ciclista ciclista) {
        ciclistas.add(ciclista);
    }

    public void imprimirDatosEquipo() {
        System.out.println("-----Información de equipo-----");
        System.out.println("Nombre del equipo: " + nombreEquipo);
        System.out.println("País: " + pais);
        System.out.println("Tiempo total del equipo: " + tiempoTotalEquipo);
    }

    public void listarNombresCiclistas() {
        System.out.println("-----Integrantes-----");
        for (Ciclista c : ciclistas) {
            System.out.println(c.getNombre());
        }
    }

    public void imprimirDatosCiclistaPorId(int id) {
        int contador = 0;
        for (Ciclista c : ciclistas) {
            if (c.getIdentificador() == id) {
                c.imprimirDatos();
                contador++;
                break;
            }
        }
        if (contador == 0) {
            System.out.println("No se encontró ningún ciclista con el ID: " + id);
        }

    }

}
