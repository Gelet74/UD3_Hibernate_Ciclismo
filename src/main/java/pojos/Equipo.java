package pojos;

import java.io.Serializable;
import java.util.*;


import javax.persistence.*;

@Entity
@Table (name="equipo")
public class Equipo implements Serializable {
	
	@Id
	@Column(name="nomeq")
	private String nombre;
	private String director;
	
	@OneToMany(mappedBy="equipo", fetch=FetchType.LAZY)
	private List<Ciclista> ciclistas = new ArrayList <Ciclista>();

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public List<Ciclista> getCiclistas() {
		return ciclistas;
	}

	public void setCiclistas(List<Ciclista> ciclistas) {
		this.ciclistas = ciclistas;
	}

	@Override
	public String toString() {
		return "Equipo [nombre=" + nombre + ", director=" + director + ", ciclistas=" + ciclistas + "]";
	}

	
	public Equipo() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int hashCode() {
		return Objects.hash(ciclistas, director, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Equipo other = (Equipo) obj;
		return Objects.equals(ciclistas, other.ciclistas) && Objects.equals(director, other.director)
				&& Objects.equals(nombre, other.nombre);
	}	
}