package Tugas_PakLalann_p11;
public class Pemilik {

    private String nama;
    private String alamat;
    private Integer jumlahMobil;
    private String[] noPlatMobil;
    private Mobil[] daftarMobil;
    
    public Pemilik(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
        this.jumlahMobil = 0;
        this.noPlatMobil = new String[5];
        this.daftarMobil = new Mobil[5];
    }

    public void beliMobil(Mobil mobil) {
        if (jumlahMobil < 5) {
            daftarMobil[jumlahMobil] = mobil;
            noPlatMobil[jumlahMobil] = mobil.getNoPlat();
            jumlahMobil++;

            System.out.println("Mobil berhasil ditambahkan!");
        } else {
            System.out.println("Maaf, pemilik hanya boleh memiliki maksimal 5 mobil.");
        }
    }

    public void jualMobil(String noPlat) {
        boolean ditemukan = false;

        for (int i = 0; i < jumlahMobil; i++) {
            if (noPlatMobil[i].equalsIgnoreCase(noPlat)) {
                for (int j = i; j < jumlahMobil - 1; j++) {
                    daftarMobil[j] = daftarMobil[j + 1];
                    noPlatMobil[j] = noPlatMobil[j + 1];
                }

                jumlahMobil--;
                daftarMobil[jumlahMobil] = null;
                noPlatMobil[jumlahMobil] = null;

                System.out.println("Mobil berhasil dijual!");
                ditemukan = true;
                break;
            }
        }

        if (ditemukan == false) {
            System.out.println("Nomor plat tidak ditemukan!");
        }
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public Integer getJumlahMobil() {
        return jumlahMobil;
    }

    public String getNoPlatMobil() {
        String hasil = "";

        for (int i = 0; i < jumlahMobil; i++) {
            hasil = hasil + noPlatMobil[i] + " ";
        }

        return hasil;
    }

    public Mobil getMobil(int index) {
        return daftarMobil[index];
    }
}
