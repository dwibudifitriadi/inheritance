import java.util.ArrayList;
import java.util.List;

class Mahasiswa {
    private String nama;
    private String nim;
    private String prodi;
    private float ipk;
    private int umur;
    private List<MataKuliah> krs;
    private int jumlahKrs;
    private Dosen dosenWali;

    public Mahasiswa() {
        this.krs = new ArrayList<>();
        this.jumlahKrs = 0;
    }

    public Mahasiswa(String nama, String nim, String prodi, float ipk, int umur) {
        this();
        setNama(nama);
        setNim(nim);
        setProdi(prodi);
        setIpk(ipk);
        setUmur(umur);
    }
    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong");
        }
        this.nama = nama;
    }
    public String getNim() {return nim;}
    public void setNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            System.out.println("NIM tidak boleh kosong");
        }
        this.nim = nim;
    }
    public String getProdi() {return prodi;}
    public void setProdi(String prodi) {
        if (prodi == null || prodi.trim().isEmpty()) {
            System.out.println("Prodi tidak boleh kosong");
        }
        this.prodi = prodi;
    }
    public float getIpk() {return ipk;}
    public void setIpk(float ipk) {
        if (ipk < 0.0f || ipk > 4.0f) {
            System.out.println("IPK harus berada antara 0.0 - 4.0");
        }
        this.ipk = ipk;
    }
    public int getUmur() {return umur;}
    public void setUmur(int umur) {
        if (umur < 17) {
            System.out.println("Umur minimal 17 tahun");
        }
        this.umur = umur;
    }
    public List<MataKuliah> getKrs() {
        return new ArrayList<>(krs);
    }
    public int getJumlahKrs() {return jumlahKrs;}
    public Dosen getDosenWali() {return dosenWali;}
    public void setDosenWali(String namadosen) {
        this.dosenWali = new Dosen(namadosen);
    }

    public void tambahMataKuliah(MataKuliah mk) {
        if (mk == null) {
            System.out.println("Mata kuliah tidak boleh null");
        }
        for (MataKuliah matkul : krs) {
            if (matkul.getKode_Matkul().equals(mk.getKode_Matkul())) {
                System.out.println("Mata kuliah dengan kode " + mk.getKode_Matkul() + " sudah ada di KRS");
            }
        }
        int totalSks = getTotalSks();
        if (totalSks + mk.getSks() > 24) {
            System.out.println("Total SKS melebihi batas maksimal 24. Total SKS saat ini: " + totalSks);
        }
        krs.add(mk);
        jumlahKrs = krs.size();
    }

    public void hapusMataKuliah(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            System.out.println("Kode mata kuliah tidak boleh kosong");
        }
        boolean ditemukan = false;
        for (int i = 0; i < krs.size(); i++) {
            if (krs.get(i).getKode_Matkul().equals(kode)) {
                krs.remove(i);
                jumlahKrs = krs.size();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Mata kuliah dengan kode " + kode + " tidak ditemukan di KRS");
        }
    }

    public void tampilKRS() {
        System.out.println("KRS Mahasiswa");
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Mata Kuliah yang Diambil: " + jumlahKrs);
        System.out.println("-----------------------------------");
        if (krs.isEmpty()) {
            System.out.println("KRS kosong");
        } else {
            for (int i = 0; i < krs.size(); i++) {
                MataKuliah mk = krs.get(i);
                System.out.println((i + 1) + ". " + mk.info());
            }
        }
        System.out.println("Total SKS: " + getTotalSks());
        System.out.println("-----------------------------------\n");
    }

    private int getTotalSks() {
        int total = 0;
        for (MataKuliah mk : krs) {
            total += mk.getSks();
        }
        return total;
    }

    void infoSingkat() {
        System.out.println("Nama : " + getNama());
        System.out.println("Prodi : " + getProdi());
        tampilkanPredikatnIpk();
    }

    void infoSingkat(Dosen dosenWali) {
        System.out.println("Nama : " + nama);
        System.out.println("Prodi : " + prodi);
        tampilkanPredikatnIpk();
        System.out.println("Dosen Wali : " + dosenWali.nama);
    }

    String predikatKelulusan(float ipk) {
        if (ipk >= 3.80) {
            return "SUMMA CUM LAUDE";
        } else if (ipk >= 3.60) {
            return "MAGNA CUM LAUDE";
        } else if (ipk >= 3.40) {
            return "CUM LAUDE";
        } else if (ipk >= 3.20) {
            return "Nigh Merit";
        } else if (ipk >= 3.00) {
            return "MERIT";
        } else {
            return "CUKUP";
        }
    }

    void tampilkanPredikatnIpk() {
        System.out.println("IPK: " + ipk);
        System.out.println("Predikat: " + predikatKelulusan(ipk));
    }
}