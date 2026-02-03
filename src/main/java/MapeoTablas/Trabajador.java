package MapeoTablas;

/**
 *
 * @author estef
 */
public class Trabajador {
    private String Nif;
    private String Descripcion;
    private String nombre;
    private String poblacion;
    private Integer tipo;
    private Integer pvpHora;
    
    public Trabajador(String Nif, String Descripcion, int tipo,String nombre,String poblacion,Integer pvpHora) {
        this.Nif = Nif;
        this.Descripcion = Descripcion;
        this.tipo = tipo;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.pvpHora = pvpHora;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    public Integer getPvpHora() {
        return pvpHora;
    }

    public void setPvpHora(Integer pvpHora) {
        this.pvpHora = pvpHora;
    }

    

    public String getNif() {
        return Nif;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public int getTipo() {
        return tipo;
    }

    public void setNif(String Nif) {
        this.Nif = Nif;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "CargaComboTrabajadores{" + "Nif=" + Nif + ", Descripcion=" + Descripcion + ", tipo=" + tipo + '}';
    }
    
    
    
}
