package Model;

import java.util.Date;

public class Prestamo {
    private int id ;
    private String libro_isbn ;
    private int socio_id ;
    private Date fecha_prestamo ;
    private Date fecha_devolucion_prevista ;
    private Date fecha_devolucion_real ;
    private Estado estado;

    public Prestamo(int id, String libro_isbn, int socio_id, Date fecha_prestamo, Date fecha_devolucion_prevista, Date fecha_devolucion_real, Estado estado) {
        this.id = id;
        this.libro_isbn = libro_isbn;
        this.socio_id = socio_id;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
        this.fecha_devolucion_real = fecha_devolucion_real;
        this.estado = estado;
    }

    public Prestamo(String libro_isbn, int socio_id, Date fecha_prestamo, Date fecha_devolucion_prevista, Date fecha_devolucion_real, Estado estado) {
        this.libro_isbn = libro_isbn;
        this.socio_id = socio_id;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
        this.fecha_devolucion_real = fecha_devolucion_real;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibro_isbn() {
        return libro_isbn;
    }

    public void setLibro_isbn(String libro_isbn) {
        this.libro_isbn = libro_isbn;
    }

    public int getSocio_id() {
        return socio_id;
    }

    public void setSocio_id(int socio_id) {
        this.socio_id = socio_id;
    }

    public Date getFecha_prestamo() {
        return fecha_prestamo;
    }

    public void setFecha_prestamo(Date fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public Date getFecha_devolucion_prevista() {
        return fecha_devolucion_prevista;
    }

    public void setFecha_devolucion_prevista(Date fecha_devolucion_prevista) {
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
    }

    public Date getFecha_devolucion_real() {
        return fecha_devolucion_real;
    }

    public void setFecha_devolucion_real(Date fecha_devolucion_real) {
        this.fecha_devolucion_real = fecha_devolucion_real;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
