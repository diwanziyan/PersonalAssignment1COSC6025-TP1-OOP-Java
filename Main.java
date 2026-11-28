package Assignment1;

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] mahasiswaArray = new Mahasiswa[5];
        mahasiswaArray[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        mahasiswaArray[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        mahasiswaArray[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        mahasiswaArray[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        mahasiswaArray[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < mahasiswaArray.length; i++) {
            System.out.println("Informasi Mahasiswa ke-" + (i + 1) + ":");
            mahasiswaArray[i].tampilkanInfo();
            mahasiswaArray[i].cekKelulusan();
            System.out.println("Predikat: " + mahasiswaArray[i].hitungPredikat());
            System.out.println();
        }

        java.util.Scanner scanner = new java.util.Scanner(System.in).useLocale(java.util.Locale.US);

        //Mencari mahasiswa berdasarkan NIM
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = scanner.nextLine();
        boolean ditemukan = false;
        for (int i = 0; i < mahasiswaArray.length; i++) {
            if (mahasiswaArray[i].getNim().equals(nimCari)) {
                ditemukan = true;

                //update IPK mahasiswa
                System.out.print("Masukkan IPK baru: ");
                double ipkBaru = scanner.nextDouble();
                mahasiswaArray[i].setIpk(ipkBaru);
                System.out.println("Data berhasil diperbarui!\n");

                // Menampilkan informasi mahasiswa yang telah diperbarui
                System.out.println("=== Data Mahasiswa ===");
                mahasiswaArray[i].tampilkanInfo();
                mahasiswaArray[i].cekKelulusan();
                System.out.println("Predikat: " + mahasiswaArray[i].hitungPredikat());
                break;
            }
        }

        // Jika mahasiswa dengan NIM yang dicari tidak ditemukan
        if (!ditemukan) {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        }
        scanner.close();
    }
}

