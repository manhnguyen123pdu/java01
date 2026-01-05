package product;

public class product {
	String id;
	String name;
	double price;
	String category;

	public product() {
		id = "";
		name = "";
		price = 0;
		category = "";
	}

	public product(String id, String name, double price, String category) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.category = category;
	}

	void displayInfo() {
		System.out.println("id: " + id + "tên SP: " + name);
		System.out.printf("giá SP: %.2f", price);
		System.out.println("loại: " + category);
	}
	void getPriceTax() {
		System.out.printf("Giá sau thuế %.2f" ,(price*1.08));
	}

}
