public class Sandal extends Product {

  private String material;

  //No argument
  public Sandal() {
    super();
    this.material = "unknown";
  }

  //Parameterized Constructor
  public Sandal(String name, double price, String material) {
    super(name, price, 0); // sandals don’t use size the same way
    this.material = material;
  }

  //Returns Material of Sandal
  public String getMaterial() {
    return material;
  }

  //Updates the material of the sandal
  public void setMaterial(String material) {
    this.material = material;
  }

  //toString method that includes superclass info
  public String toString() {
    return super.toString() + " | Material: " + material;
  }
}
