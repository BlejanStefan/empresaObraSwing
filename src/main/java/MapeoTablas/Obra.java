package MapeoTablas;

import java.util.Objects;

/**
 *
 * @author estef
 */
public class Obra {
    private String codObra;
    private String descripcion;
    private String fechaFin;

    public Obra(String codObra, String descripcion, String fechaFin) {
        this.codObra = codObra;
        this.descripcion = descripcion;
        this.fechaFin = fechaFin;
    }
    public Obra(String codObra, String descripcion){
        this(codObra,descripcion,null);
    }

    public String getCodObra() {
        return codObra;
    }

    public void setCodObra(String codObra) {
        this.codObra = codObra;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return   codObra + " - " + descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 61 * hash + Objects.hashCode(this.codObra);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Obra other = (Obra) obj;
        return Objects.equals(this.codObra, other.codObra);
    }
    
    
}
