package com.sonu.ITC;

public class RestaurentSystem {

	public static void main(String[] args) {
		
		System.out.println("Welcome to KFC Restaurant!!!");
		Restaurent r = new Restaurent("");
		
		Waiter w = new Waiter(r);
		
		Chef c = new Chef(r);
		
		w.acceptOrder("fried chicken");
		w.start();
		c.start();
		

	}

}
