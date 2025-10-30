public class Main {
    public static void main(String[] args) {
        Dokter dokter1 = new Dokter("dr. Andi", "Jantung");
        Pasien pasien1 = new Pasien("Fiari", 21);

        System.out.println("Dokter: " + dokter1.getNama() + " (Spesialis " + dokter1.getSpesialis() + ")");
        System.out.println("Pasien: " + pasien1.getNama() + " (Umur " + pasien1.getUmur() + " tahun)");
        System.out.println("Hubungan: " + dokter1.getNama() + " menangani " + pasien1.getNama());
    }
}
