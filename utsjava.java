import java.util.Scanner;

public class utsjava {

    String nama_kucing;
    int umur_kucing;
    double berat_kucing;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        utsjava kucing = new utsjava();

        System.out.println(" DATA KUCING ");
        System.out.print("Nama Kucing : ");
        kucing.nama_kucing = input.nextLine();

        System.out.print("Umur Kucing : ");
        kucing.umur_kucing = input.nextInt();
        input.nextLine();

        System.out.print("Berat Kucing : ");
        kucing.berat_kucing = input.nextDouble();

        input.close();

        kucing.dataKucing();
        kucing.kesehatanKucing();
    }

    void dataKucing() {
        System.out.println("DATA KUCING");
        System.out.println("Nama :" + nama_kucing);
        System.out.println("Umur :" + umur_kucing);
        System.out.println("Berat :" + berat_kucing + " kg");
    }

    void kesehatanKucing() {
        if (berat_kucing < 3) {
            System.out.println("Kucing terlalu kurus");
        } else if (berat_kucing <= 6) {
            System.out.println("Berat badan kucing ideal");
        } else {
            System.out.println("kucing terlalu gemuk");
        }    
    }
}
