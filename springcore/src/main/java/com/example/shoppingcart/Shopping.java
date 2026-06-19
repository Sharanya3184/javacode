package com.example.shoppingcart;

public class Shopping {
	private Item item;


	@Override
	public String toString() {
		return "Shopping [item=" + item + "]";
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}

	

}
