class GoodsBogie {
    String type;
    String cargo;

    // Constructor (ONLY type)
    GoodsBogie(String type) {
        this.type = type;
    }

    // Method to assign cargo
    void assignCargo(String cargo) {

        // Rule: Rectangular cannot carry Petroleum
        if (type.equals("Rectangular") && cargo.equals("Petroleum")) {
            throw new CargoSafetyException(
                    "Unsafe: Rectangular bogie cannot carry Petroleum"
            );
        }

        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return type + " → " + cargo;
    }
}