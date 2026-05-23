package co.edu.udistrital.model;

public class EmpleadoDTO extends PersonaDTO {

    protected double salarioBasico;
    protected int dias;

    
    public EmpleadoDTO() {
		super();
	}

	public EmpleadoDTO(String id, String nombre) {
        super(id, nombre);
    }

    public EmpleadoDTO(double salarioBasico, int dias, String id, String nombre) {
        super(id, nombre);
        this.salarioBasico = salarioBasico;
        this.dias = dias;
    }

    public double getSalarioBasico() {
        return salarioBasico;
    }

    public void setSalarioBasico(double salarioBasico) {
        this.salarioBasico = salarioBasico;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

}
