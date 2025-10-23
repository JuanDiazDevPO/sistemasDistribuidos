package co.edu.unbosque.shopease_app.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Entity
@Getter
@Setter

@Table(name="proveedores")
public class ProveedorModel {

    @Id
    @JsonIgnore
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_proveedor;

    @NotNull(message = "El nombre de la categoría no puede ser nulo")
    private String nombre;

	public int getId_Proveedor() {
		return id_proveedor;
	}

	public void setId_Proveedor(int id_Proveedor) {
		this.id_proveedor = id_Proveedor;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "ProveedorModel [id_Proveedor=" + id_proveedor+ ", nombre=" + nombre + ", getId_Proveedor()="
				+ getId_Proveedor() + ", getNombre()=" + getNombre() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
