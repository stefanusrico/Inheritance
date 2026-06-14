class Mobil extends Kendaraan {
    int jumlahPintu;

    // Konstruktor Subclass
    public Mobil(String merk, int jumlahPintu) {
        // Menggunakan keyword 'super' untuk memanggil konstruktor Superclass
        super(merk);
        this.jumlahPintu = jumlahPintu;
    }

    // Memodifikasi (Override) method dari Superclass
    @Override
    public void nyalakanMesin() {
        System.out.println("Mesin mobil " + merk + " dinyalakan. Brum brum brum!");
    }

    // Method spesifik yang hanya ada di Subclass
    public void bukaPintu() {
        System.out.println("Membuka " + jumlahPintu + " pintu mobil.");
    }
}