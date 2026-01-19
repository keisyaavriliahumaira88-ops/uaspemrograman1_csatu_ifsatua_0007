import java.util.Scanner;

public class uas2026 {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);
        String cf;
        do { 
            System.out.println("menu");
            System.out.println("nama peminjam");
            System.out.println("judul buku");
            System.out.println("jumlah hari peminjaman");
            System.out.println("jenis anggota");
            System.out.println("masukkan pilihan");
            int pilihan = ns.nextInt();
            ns.nextLine();
        switch (pilihan) {
                case 1 :
                    System.out.println("siswa");
                    break;
                case 2 :
                    System.out.println("mahasiswa");
                    break;
                case 3 :
                    System.out.println("umum");
                default:
                    break;

    }

            System.out.println("apakah anda ingin mengulangi ? YA/NO");
            cf = ns.nextLine();

        } while (cf.equalsIgnoreCase("YA"));
        

    }
    
}

        
