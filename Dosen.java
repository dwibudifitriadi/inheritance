/**
 * Class Dosen extends Person
 * Inheritance: Dosen IS-A Person
 * Semua atribut tetap dipertahankan seperti semula
 */
public class Dosen {
    String nama;
    int nidn;
    String prodi;
    boolean status;
    public Dosen (String nama, int nidn, String prodi, boolean status){
        this.nama = nama;
        this.nidn = nidn;
        this.prodi = prodi;
        this.status = status;
    }
    public Dosen (String nama){
        this.nama = nama;
    }
    void info(){
        System.out.println("Nama dosen : "+nama);
        System.out.println("NIDN : "+nidn);
        System.out.println("Prodi : "+prodi);
        System.out.println("Status : "+validasiStatus(status));
    }
    String validasiStatus(Boolean status){
        return status == true ? "Dosen tetap" : "Dosen tidak tetap";
    }
    

    
    // Method yang menggunakan method dari parent class
    public void tampilkanInfoLengkap() {
        System.out.println("=== INFO  ===");
        System.out.println("NIDN: " + nidn);
        System.out.println("Status: " + validasiStatus(status));
    }
}
