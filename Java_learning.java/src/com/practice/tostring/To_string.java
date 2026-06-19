package com.practice.tostring;

import java.util.Objects;

class lap{
	String model;
	int price;
	
	public String toString() 
	{
		return model + " : " + price;
	}
	
//	public boolean equals(lap that) {
//		(this.model.equals(that.model) && this.price == that.price)
//	}

	@Override
	public int hashCode() {
		return Objects.hash(model, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		lap other = (lap) obj;
		return Objects.equals(model, other.model) && price == other.price;
	}
	
}
public class To_string {
	public static void main(String[] args) {
		
		lap obj=new lap();
		
		obj.model = "Lenova NOQ";
		obj.price = 234523;
		
		System.out.println(obj.toString());
		
		
	}

}
