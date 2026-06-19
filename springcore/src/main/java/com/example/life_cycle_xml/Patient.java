package com.example.life_cycle_xml;

public class Patient {
	@Override
	public String toString() {
		return "Patient [id=" + id + "]";
	}

	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void hi() {
		System.out.println("Hi method");
	}

	public void bye() {
		System.out.println("Bye method");
	}

}
