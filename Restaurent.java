package com.sonu.ITC;

public class Restaurent {
	private String name;
	private String order;
	boolean isOrderReady = false;
	
	public Restaurent(String name) {
		super();
		this.name = name;
	}
	
	public synchronized void placeOrder(String order) {
		System.out.println("Waiter: Placed order for "+order);
		while(!isOrderReady) {
			this.order = order;
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	
			System.out.println("Waiter:Serving the "+order);
			isOrderReady = false;
	}
		
		
	}
	
	public synchronized void prepareOrder() {
		System.out.println("Chef: Preparing "+order);
		while(!isOrderReady) {
		try {
		Thread.sleep(1000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		System.out.println("Chef: "+order+" is ready!");
		notify();
		isOrderReady = true;
	}
		
	}
	
	public String getRestaurentName() {
		return this.name;
	}
}
