package com.sonu.ITC;

public class Chef extends Thread{
	
	private Restaurent restaurent;

	
	public Chef(Restaurent restaurent) {
		super();
		this.restaurent = restaurent;
	}
	
	@Override
	public void run() {
		restaurent.prepareOrder();
	}
	
}
