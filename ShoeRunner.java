public class ShoeRunner {
  public static void main(String[] args) {

    // Create a few Shoe objects
    Shoe shoe1 = new Shoe("Air Max", 89.99, 10);
    Shoe shoe2 = new Shoe("Classic Sneaker", 59.99, 8);
    
    // Create a Sandal object
    Sandal sandal1 = new Sandal("Beach Slide", 29.99, "rubber");

    // Test Shoe methods
    System.out.println(shoe1.getName());
    System.out.println(shoe1.getPrice());
    System.out.println(shoe1.getSize());
    shoe1.setSize(11);
    System.out.println(shoe1.getSize());
    System.out.println(shoe1);

    // Test Sandal methods
    System.out.println(sandal1.getName());
    System.out.println(sandal1.getMaterial());
    sandal1.setMaterial("leather");
    System.out.println(sandal1);
  }
}
