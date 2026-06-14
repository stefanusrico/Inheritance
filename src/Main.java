public static void main(String[] args) {
    // Membuat objek dari Subclass Mobil
    Mobil mobilku = new Mobil("Toyota", 4);

    // Memanggil method hasil overriding
    mobilku.nyalakanMesin();

    // Memanggil method spesifik dari Subclass
    mobilku.bukaPintu();
}