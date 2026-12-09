package com.pinsearch.model;

//Partes de un documento y el peso que aporta cada una al puntaje.

public enum FieldType {
	
	TITLE(3.0), DESCRIPTION(1.0), TAG(2.0);
	
	private final double weight;
	
	private FieldType(double weight) {
		this.weight = weight;
	}
	
	public double getWeight() {
		return weight;
	}

}
