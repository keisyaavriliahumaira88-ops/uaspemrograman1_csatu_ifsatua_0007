import java.util.Scanner;

public class uasdata2 {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);
        String cf;
        do { 
            System.out.println("siswa");
            System.out.println("mahasiswa");
            System.out.println("umum");
            int pilihan = ns.nextInt();
            ns.nextLine();
        switch (pilihan){
            case 1 :
                System.out.println("1000");
                break;
            case 2 :
                System.out.println("1500");
                break;
            case 3 :
                System.out.println("2000");
                break;
            default:
                break;

        }        
            System.out.println("Apakah anda ingin mengulangi YA/NO");
            cf = ns.nextLine();    
        
        } while (cf.equalsIgnoreCase("YA"));
    }
    
}
