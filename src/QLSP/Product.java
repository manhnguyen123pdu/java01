package QLSP;

public class Product {
	private String id ;
	private String name;
	private double price;
	private String describle;
	public Product(String id, String name, double price, String describle) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.describle = describle;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getDescrible() {
		return describle;
	}
	public void setDescrible(String describle) {
		this.describle = describle;
	}
	public String getId() {
		return id;
	}
	
}
