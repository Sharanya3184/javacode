package com.practice.Switch;

public class Switch {
	
	public static void main(String[] args) {
		int num=42;
		String size;
		
		switch(num){
		
		case 29:
			size ="small";
			break;
		
		case 42:
			size = "medium";
			break;
			  
		case 48:
			size = "large";
			break;
			
		default :
			size="Unknown";
			break;
		}
		System.out.println("Size:" + size);
	}
}
