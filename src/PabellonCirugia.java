import java.util.Objects;

public class PabellonCirugia {
    private  int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int numero, String especialidad, Estado estado) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = estado;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return this.numero + ", " + this.especialidad + ", "+ this.estado;
    }

    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;

        PabellonCirugia pabellon =(PabellonCirugia) otro;
        return Objects.equals(numero, pabellon.numero);
    }

}
