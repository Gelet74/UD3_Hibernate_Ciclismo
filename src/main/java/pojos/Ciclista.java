package pojos;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.persistence.*;



@Entity
@Table (name="ciclista")
public class Ciclista implements Serializable {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer dorsal;
	private String nombre;
	private Date nacimiento;
	
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn (name="nomeq")
	private Equipo equipo;
	
	@OneToMany( mappedBy= "ciclista", fetch=FetchType.LAZY)
	private List<Etapa> etapas = new ArrayList <Etapa>();
	
	
	public Integer getDorsal() {
		return dorsal;
	}
	public void setDorsal(Integer dorsal) {
		this.dorsal = dorsal;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Date getNacimiento() {
		return nacimiento;
	}
	public void setNacimiento(Date nacimiento) {
		this.nacimiento = nacimiento;
	}
	public Equipo getEquipo() {
		return equipo;
	}
	public void setEquipo(Equipo equipo) {
		this.equipo = equipo;
	}

	public Ciclista() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public int hashCode() {
		return Objects.hash(dorsal, nacimiento, nombre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ciclista other = (Ciclista) obj;
		return Objects.equals(dorsal, other.dorsal) && Objects.equals(nacimiento, other.nacimiento)
				&& Objects.equals(nombre, other.nombre);
	}
	@Override
	public String toString() {
		return "Ciclista [dorsal=" + dorsal + ", nombre=" + nombre + ", nacimiento=" + nacimiento + "]";
	}
	
	

	
	
}