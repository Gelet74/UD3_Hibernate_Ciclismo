package pojos;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.*;


@Entity
@Table (name="etapa")
public class Etapa implements Serializable  {

	@Id
	@Column(name="netapa")
	private Integer netapa;
	private Integer km;
	private String salida;
	private String llegada;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn (name="dorsal")
	private Ciclista ciclista;

	public Integer getNetapa() {
		return netapa;
	}

	public void setNetapa(Integer netapa) {
		this.netapa = netapa;
	}

	public Integer getKm() {
		return km;
	}

	public void setKm(Integer km) {
		this.km = km;
	}

	public String getSalida() {
		return salida;
	}

	public void setSalida(String salida) {
		this.salida = salida;
	}

	public String getLlegada() {
		return llegada;
	}

	public void setLlegada(String llegada) {
		this.llegada = llegada;
	}

	public Ciclista getCiclista() {
		return ciclista;
	}

	public void setCiclista(Ciclista ciclista) {
		this.ciclista = ciclista;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ciclista, km, llegada, netapa, salida);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Etapa other = (Etapa) obj;
		return Objects.equals(ciclista, other.ciclista) && Objects.equals(km, other.km)
				&& Objects.equals(llegada, other.llegada) && Objects.equals(netapa, other.netapa)
				&& Objects.equals(salida, other.salida);
	}

	@Override
	public String toString() {
		return "Etapa [netapa=" + netapa + ", km=" + km + ", salida=" + salida + ", llegada=" + llegada + ", ciclista="
				+ ciclista + "]";
	}

	public Etapa() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
