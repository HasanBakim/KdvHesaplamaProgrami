import java.util.Scanner;

public class OrtalamaHesaplama {
    public static void main(String[] args) {
        int turkce, matematik;
        Scanner input = new Scanner(System.in);

        System.out.print("Turkce Notunuz:");
        turkce = input.nextInt();

        System.out.print("Matematik Notunuz:");
        matematik = input.nextInt();

        int ortalama = (turkce + matematik) / 2;
        boolean kosul1 = ortalama >= 60;
        boolean kosul2 = ortalama < 60;
        boolean sonuc = !kosul2;

        String deneme = sonuc ? "Sınıfı Geçtiniz" : "Sınıfta Kaldınız";

        System.out.println("Not Ortalamanız:" + ortalama + " " + deneme);

    }
    
}
