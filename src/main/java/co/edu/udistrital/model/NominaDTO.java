package co.edu.udistrital.model;

public class NominaDTO extends EmpleadoDTO {
	
	

    public NominaDTO() {
		super();
	}

	public NominaDTO(String id, String nombre) {
        super(id, nombre);
    }

    public NominaDTO(double salarioBasico, int dias, String id, String nombre) {
        super(salarioBasico, dias, id, nombre);
    }

  
    public double getAuxilioTransporte() {
        if (salarioBasico <= 3500000) {
            return 250000;
        } else {
            return 0;
        }
    }

    
    public double getSalud() {
        return Math.round(getSalarioMes() * 0.04);
    }

    
    public double getPension() {
        return Math.round(getSalarioMes() * 0.04);
    }

    
    public double getSalarioMes() {
        return (salarioBasico / 30) * dias;
    }

    
    public double getSalarioNeto() {
        return Math.round(getSalarioMes() - getSalud() - getPension() + getAuxilioTransporte());
    }
}
