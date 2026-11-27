package Week9;

public class anasinif {
        public static void main(String[] args) {

            dugum kok = new dugum(50, "Ali", "Yılmaz");

            kok.recEkle(kok, new dugum(30, "Ahmet", "Kaya"));
            kok.recEkle(kok, new dugum(70, "Mehmet", "Demir"));
            kok.recEkle(kok, new dugum(35, "Fatih", "Çelik"));

            dugum sonuc = kok.recArama(kok, 35);

            if (sonuc != null) {
                System.out.println("Öğrenci bulundu.");
                System.out.println("Key: " + sonuc.key);
                System.out.println("Ad: " + sonuc.ad);
                System.out.println("Soyad: " + sonuc.soyAd);
            } else {
                System.out.println("Öğrenci bulunamadı.");
            }
            System.out.println("============Once Gezinti================");
            kok.onceGezinti(kok);
            System.out.println("==============Sonra Gezinti==============");
            kok.sonraGezinti(kok);
            System.out.println("=========Ara Gezinme===================");
            kok.araGezinme(kok);
        }
}
