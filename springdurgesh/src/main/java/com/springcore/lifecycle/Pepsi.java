package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Pepsi implements InitializingBean,DisposableBean{
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Pepsi() {
		super();

	}

	@Override
	public String toString() {
		return "Pepsi [price=" + price + "]";
	}

	public void afterPropertiesSet() throws Exception {
		//works as init method 
		System.out.println("taking pepsi : init");
	}

	public void destroy() throws Exception {
		//works as destroy method
		System.out.println("Empty pepsi pay bill now : destroy");
		
	}
	
	
}
