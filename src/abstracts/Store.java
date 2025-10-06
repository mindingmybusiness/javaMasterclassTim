package abstracts;


import java.util.ArrayList;

record OrderItem(int qty, ProductForSale prod) {
	
}
public class Store {

	private static ArrayList<ProductForSale> storeProducts = new ArrayList<>();
	
	public static void main(String args[]) {
		storeProducts.add(new ArtObject("Painting", 1350, "Colorless painting, one of its kind"));
		storeProducts.add(new ArtObject("Sculpture", 150, "Toothbrush carved product, only two available"));

		storeProducts.add(new Furniture("Bed", 500, "Teak wood make"));
		storeProducts.add(new Furniture("Lamp", 200, "Tiffany lamp"));
		listProducts();
		
		System.out.println("\n Order 1");
		var order1 = new ArrayList<OrderItem>();
		addItemToOrder(order1, 1, 2);
		addItemToOrder(order1, 0, 1);
		printOrder(order1);
		
		System.out.println("\n Order 2");
		var order2 = new ArrayList<OrderItem>();
		addItemToOrder(order2, 3, 5);
		addItemToOrder(order2, 0, 1);
		addItemToOrder(order2, 2, 1);
		printOrder(order2);
	}
	
	public static void listProducts() {
		for(var item: storeProducts) {
			System.out.println("-".repeat(30));
			item.showDetails();
		}
	}
	
	public static void addItemToOrder(ArrayList<OrderItem> order, int orderIndex, int qty) {
		order.add(new OrderItem(qty, storeProducts.get(orderIndex)));
	}
	
	public static void printOrder(ArrayList<OrderItem> order) {
		double salesTotal = 0;
		for(var item: order) {
			item.prod().printPricedItem(item.qty());
			salesTotal += item.prod().getSalesPrice(item.qty());
		}
		
		System.out.println("Sales Total = "+ salesTotal);
	}
}
