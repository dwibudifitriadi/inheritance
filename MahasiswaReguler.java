import java.util.List;

/**
 * Class MahasiswaReguler extends Mahasiswa
 * Inheritance: MahasiswaReguler IS-A Mahasiswa
 * Status: Reguler
 */
class MahasiswaReguler extends Mahasiswa {
    
    public MahasiswaReguler() {
        super();
    }
    
    public MahasiswaReguler(String nama, String nim, String prodi, float ipk, int umur) {
        super(nama, nim, prodi, ipk, umur);
    }
    
    /**
     * Method untuk mendapatkan status mahasiswa
     * @return String status mahasiswa (Reguler)
     */
    public String getStatusMahasiswa() {
        return "Reguler";
    }
    
    /**
     * Override method infoSingkat untuk menampilkan status
     */
    @Override
    void infoSingkat() {
        System.out.println("Nama : " + getNama());
        System.out.println("NIM : " + getNim());
        System.out.println("Prodi : " + getProdi());
        System.out.println("Status : " + getStatusMahasiswa());
        tampilkanPredikatnIpk();
    }
    
    /**
     * Override method infoSingkat dengan dosen wali untuk menampilkan status
     */
    @Override
    void infoSingkat(Dosen dosenWali) {
        System.out.println("Nama : " + getNama());
        System.out.println("NIM : " + getNim());
        System.out.println("Prodi : " + getProdi());
        System.out.println("Status : " + getStatusMahasiswa());
        tampilkanPredikatnIpk();
        System.out.println("Dosen Wali : " + dosenWali.nama);
    }
    
    /**
     * Override method tampilKRS untuk menampilkan status
     */
    @Override
    public void tampilKRS() {
        System.out.println("KRS Mahasiswa");
        System.out.println("Nama: " + getNama());
        System.out.println("NIM: " + getNim());
        System.out.println("Status: " + getStatusMahasiswa());
        System.out.println("Mata Kuliah yang Diambil: " + getJumlahKrs());
        System.out.println("-----------------------------------");
        if (getKrs().isEmpty()) {
            System.out.println("KRS kosong");
        } else {
            List<MataKuliah> krsList = getKrs();
            for (int i = 0; i < krsList.size(); i++) {
                MataKuliah mk = krsList.get(i);
                System.out.println((i + 1) + ". " + mk.info());
            }
        }
        System.out.println("Total SKS: " + getTotalSksDisplay());
        System.out.println("-----------------------------------\n");
    }
    
    /**
     * Helper method untuk mendapatkan total SKS (karena getTotalSks() private di parent)
     */
    private int getTotalSksDisplay() {
        int total = 0;
        for (MataKuliah mk : getKrs()) {
            total += mk.getSks();
        }
        return total;
    }
}

