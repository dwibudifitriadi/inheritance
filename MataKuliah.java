class MataKuliah {
    private String kode_matkul, nama_mk;
    private int sks;

    public String getKode_Matkul(){
        return kode_matkul;
    }
    public String getNama_mk(){
        return nama_mk;
    }
    public int getSks(){
        return sks;
    }
    public void setNama_mk(String nama_mk){
        this.nama_mk = nama_mk;
    }
    public void setKode_matkul(String kode_matkul){
        if (kode_matkul == null || kode_matkul.trim().isEmpty()) {
            System.out.println("Kode matkul ga boleh kosong.");
        }
        this.kode_matkul = kode_matkul;
    }
    public void setSks(int sks){
        if (sks < 1 || sks > 6) {
            System.out.println("SKS harus berada antara 1-6");
        }
        this.sks = sks;
    }
    public String info() {
        return kode_matkul + " - " + nama_mk + " (" + sks + " SKS)";
    }
}