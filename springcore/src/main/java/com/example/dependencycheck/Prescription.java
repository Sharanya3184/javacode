package com.example.dependencycheck;

import java.util.List;

public class Prescription {
	private int id;

	@Override
	public String toString() {
		return "Prescription [id=" + id + ", patientname=" + patientname + ", medicine=" + medicine + "]";
	}

	private String patientname;
	private List<String> medicine;

	public int getId() {
		return id;
	}

	
	public void setId(int id) {
		this.id = id;
	}

	public String getPatientname() {
		return patientname;
	}

	public void setPatientname(String patientname) {
		this.patientname = patientname;
	}

	public List<String> getMedicine() {
		return medicine;
	}

	public void setMedicine(List<String> medicine) {
		this.medicine = medicine;
	}

}
