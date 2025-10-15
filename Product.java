public class Product {

  // Instance variables shared by all products
  private String name;
  private double price;
  private int size;

  //No argument constructor
  public Product() {
    this.name = "Unnamed Product";
    this.price = 0.0;
    this.size = 0;
  }

  //Parameterized Constructor
  public Product(String name, double price, int size) {
    this.name = name;
    this.price = price;
    this.size = size;
  }

  //Returns the Name of the Product
  public String getName() {
    return name;
  }

  //Returns the price of the product
  public double getPrice() {
    return price;
  }

  //Returns the size of the product
  public int getSize() {
    return size;
  }

  //Updates the name of the product
  public void setName(String name) {
    this.name = name;
  }

  //Updates the price of the product
  public void setPrice(double price) {
    this.price = price;
  }

  //Updates the size of the product
  public void setSize(int size) {
    this.size = size;
  }

  //Returns a string describing the product 
   
  public String toString() {
    return "Product: " + name + ", Price: $" + price + ", Size: " + size;
  }
}
