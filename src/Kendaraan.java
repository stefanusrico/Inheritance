class Kendaraan {
    String merk;

    // Konstruktor Superclass
    public Kendaraan(String merk) {
        this.merk = merk;
    }

    // Method umum (behaviour) dari Superclass
    public void nyalakanMesin() {
        System.out.println("Mesin kendaraan " + merk + " dinyalakan. Vroom!");
    }
}