import java.util.*;

class MataKuliah {
    String kode;
    String nama;
    int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }
}

class Mahasiswa {
    String nim;
    String nama;
    String kps;
    List<MataKuliah> krs = new ArrayList<>();
    int MAX_SKS = 24;

    public Mahasiswa(String nim, String nama, String kps) {
        this.nim = nim;
        this.nama = nama;
        this.kps = kps;
    }

    public boolean tambahMK(MataKuliah mk) {
        int total = 0;
        for (MataKuliah m : krs) total += m.sks;
        if (total + mk.sks > MAX_SKS) {
            System.out.println("Melebihi batas SKS!");
            return false;
        }
        krs.add(mk);
        return true;
    }

    public void cetakKRS() {
        System.out.println("===== KARTU RENCANA STUDI (KRS) =====");
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("-------------------------------------- ");

        System.out.println("Daftar Mata Kuliah:");
        int total = 0;
        for (MataKuliah m : krs) {
            System.out.println("- " + m.kode + " - " + m.nama + " (" + m.sks + " SKS)");
            total += m.sks;
        }

        System.out.println("-------------------------------------- ");
        System.out.println("Total SKS: " + total + " ");
        System.out.println("Disetujui oleh:");
        System.out.println("KPS: " + kps);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa : ");
        String nim = sc.nextLine();

        System.out.print("Masukkan Nama mahasiswa : ");
        String nama = sc.nextLine();

        System.out.print("Masukkan nama KPS: ");
        String kps = sc.nextLine();

        Mahasiswa m = new Mahasiswa(nim, nama, kps);

        System.out.print("Berapa mata kuliah yang ingin diambil? ");
        int jumlah = sc.nextInt(); sc.nextLine();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println(" Mata Kuliah ke-" + i);
            System.out.print("Kode MK   : ");
            String kode = sc.nextLine();

            System.out.print("Nama MK   : ");
            String namaMK = sc.nextLine();

            System.out.print("Jumlah SKS: ");
            int sks = sc.nextInt(); sc.nextLine();

            m.tambahMK(new MataKuliah(kode, namaMK, sks));
        }

        m.cetakKRS();
    }
}
