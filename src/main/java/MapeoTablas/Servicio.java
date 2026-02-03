package MapeoTablas;

/**
 *
 * @author estef
 */
public class Servicio {
    private String nifTrabajador;
    private String codObras;
    private String fecha;
    private String horaInicio;
    private String horaFin;

    public Servicio(String nifTrabajador, String codObras, String fecha, String horaInicio, String horaFin) {
        this.nifTrabajador = nifTrabajador;
        this.codObras = codObras;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getNifTrabajador() {
        return nifTrabajador;
    }

    public void setNifTrabajador(String nifTrabajador) {
        this.nifTrabajador = nifTrabajador;
    }

    public String getCodObras() {
        return codObras;
    }

    public void setCodObras(String codObras) {
        this.codObras = codObras;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }
    
}
