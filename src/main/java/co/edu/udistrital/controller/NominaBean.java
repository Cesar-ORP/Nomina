package co.edu.udistrital.controller;

import java.io.Serializable;
import co.edu.udistrital.model.NominaDAO;
import co.edu.udistrital.model.NominaDTO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("Nom")
@RequestScoped
public class NominaBean implements Serializable {

	private static final long serialVersionUID = 1L;

	
	private NominaDTO dto;

	
	public NominaBean() {
		this.dto = new NominaDTO();
	}

	public NominaDTO getDto() {
		return dto;
	}

	public void setDto(NominaDTO dto) {
		this.dto = dto;
	}

	public String ingresarNomina() {
		NominaDTO nuevo = new NominaDTO(dto.getSalarioBasico(), dto.getDias(), dto.getId(), dto.getNombre());
		NominaDAO.lista.add(nuevo);

		
		this.dto = new NominaDTO();

		return "salida.xhtml";
	}
}