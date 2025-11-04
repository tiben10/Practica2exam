package com.example.demo.Models.entity;

import java.io.Serializable;
//import java.sql.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="mmarycielo")
public class MPractica implements Serializable{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="midmarycielo")
	public long mId;
	
	@Column(name="mnombre",length=20,nullable=false)
	public String mNombre;
	
	@Column(name="mapellido",length=20,nullable=false)
	public String mApellido;
	
	@Column(name="mdni",length=20,nullable=false)
	public String mDni;

	@Column(name="mdireccion",length=20,nullable=false)
	public String mDireccion;

	

	public long getmId() {
		return mId;
	}

	public void setmId(long mId) {
		this.mId = mId;
	}

	public String getmNombre() {
		return mNombre;
	}

	public void setmNombre(String mNombre) {
		this.mNombre = mNombre;
	}

	public String getmApellido() {
		return mApellido;
	}

	public void setmApellido(String mApellido) {
		this.mApellido = mApellido;
	}

	public String getmDni() {
		return mDni;
	}

	public void setmDni(String mDni) {
		this.mDni = mDni;
	}

	public String getmDireccion() {
		return mDireccion;
	}

	public void setmDireccion(String mDireccion) {
		this.mDireccion = mDireccion;
	}
	
	
}
