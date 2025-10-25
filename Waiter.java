package com.sonu.ITC;

public class Waiter extends Thread{
	private Restaurent restaurent;
	private String orderName;
	public Waiter() {
		
	}
	public Waiter(Restaurent restaurent) 
	{
		super();
		this.restaurent = restaurent;
	}
	
	@Override
	public void run() {
		restaurent.placeOrder(orderName);
	}
	
	public void acceptOrder(String orderName) {
		this.orderName=orderName;
	}
	
	
}
