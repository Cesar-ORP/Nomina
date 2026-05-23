package co.edu.udistrital.model;

import java.util.ArrayList;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@RequestScoped
@Named("NomDAO")
public class NominaDAO {
	public static ArrayList<NominaDTO> lista = new ArrayList<NominaDTO>();

	public ArrayList<NominaDTO> getLista() {
		return lista;
	}

	
	
	
}
