class Bogie {
    String name;
    int capacity;
    String type; // Passenger or Goods

    // Constructor
    Bogie(String name, int capacity, String type) {
        this.name = name;
        this.capacity = capacity;
        this.type = type;
    }

    // For clean printing
    @Override
    public String toString() {
        return name + " → " + capacity;
    }
}