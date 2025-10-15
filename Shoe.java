  //No-argument constructor
  public Shoe() {
    super();
    this.hasLaces = true;
  }

  //Parameterized constructor
  public Shoe(String name, double price, int size) {
    super(name, price, size);
    this.hasLaces = true;
  }

  //Returns true if shoe has laces
  public boolean getLacesStatus() {
    return hasLaces;
  }

  //Updates lace status
  public void setLacesStatus(boolean hasLaces) {
    this.hasLaces = hasLaces;
  }

  //toString method that includes superclass info
  public String toString() {
    return super.toString() + " | Has Laces: " + hasLaces;
  }
}
