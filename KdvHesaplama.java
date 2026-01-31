import java.util.Scanner;

public class KdvHesaplama {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double tutar, kdvOran = 0.18;

        System.out.print("Ücret Tutarını Giriniz:");
        tutar = input.nextDouble();

        double toplam = (tutar * kdvOran) + tutar;

            // 1000 yada 1000den büyükse KDVyi 8% hesaplayacak şekilde programlandı.
        boolean kosul1 = tutar >= 1000;
        boolean kosul2 = tutar < 1000;
        boolean sonuc = !kosul2;
        
        Double kdv2 = sonuc ? 0.08 : 0.18;
        
        Double sonuc2 = (tutar * kdv2) + tutar;

        System.out.println("Tutar:" + tutar);
        System.out.println("KDV Oranı:" + kdv2);
        System.out.println("KDV'li Tutar:" + sonuc2);
        
    }
    
}
