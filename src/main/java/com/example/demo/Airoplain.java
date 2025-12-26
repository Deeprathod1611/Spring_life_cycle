package com.example.demo;

public class Airoplain {
	
	private int price;
	private String Figthname;
	public void setPrice(int price) {
		System.out.println("set the value");
		this.price = price;
	}
	public void setFigthname(String figthname) {
		Figthname = figthname;
	}
	public int getPrice() {
		return price;
	}
	public String getFigthname() {
		return Figthname;
	}
	@Override
	public String toString() {
		return "Airoplain [price=" + price + ", Figthname=" + Figthname + "]";
	}
	public void init()
	{
		System.out.println("initailized the bean congifuration");
	}
	public void destroy()
	{
		System.out.println("clean up memory");
	}


}
