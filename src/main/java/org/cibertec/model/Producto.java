package org.cibertec.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
//@Setter
//@Getter
@Table(name="productos")
public class Producto implements Serializable {
	
	private static final long serialVersionUID=1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_prod")
	private int idProd;
	
	@NonNull
	@Column(nullable=false,length=100, name="nom_prod")
	private String nomProd;
	
	@ManyToOne
	@JoinColumn(name="id_cate",nullable=false)
	private Categoria categoria;
	
	@Column(nullable=false, name="stock_actual")
	private int stockActual;

	public Producto() {

	}

	public int getIdProd() {
		return idProd;
	}

	public void setIdProd(int idProd) {
		this.idProd = idProd;
	}

	public String getNomProd() {
		return nomProd;
	}

	public void setNomProd(String nomProd) {
		this.nomProd = nomProd;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public int getStockActual() {
		return stockActual;
	}

	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	
	
	
	
	
	

}
