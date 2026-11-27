package Week9;

public class dugum {
    int key;
    String ad;
    String soyAd;

    // Sol ve sağ düğüm referansları
    dugum sag, sol;

    dugum(int key, String ad, String soyAd) {
        this.key = key;
        this.ad = ad;
        this.soyAd = soyAd;
        sag = sol = null;
    }

    // Recursive ekleme
    void recEkle(dugum kok, dugum yeni) {
        if (yeni.key < kok.key) {
            if (kok.sol == null) {
                kok.sol = yeni;
            } else {
                recEkle(kok.sol, yeni);
            }
        } else {
            if (kok.sag == null) {
                kok.sag = yeni;
            } else {
                recEkle(kok.sag, yeni);
            }
        }
    }

    // Recursive arama
    dugum recArama(dugum kok, int arananKey) {

        // Aranan düğüm bulunamadı
        if (kok == null) {
            return null;
        }

        // Aranan düğüm bulundu
        if (kok.key == arananKey) {
            return kok;
        }

        // Sol alt ağaçta ara
        if (arananKey < kok.key) {
            if(kok.sol==null)
                return null;
            return recArama(kok.sol, arananKey);
        }

        // Sağ alt ağaçta ara
        else {
            if (kok.sag==null){
                return null;
            }
            return recArama(kok.sag, arananKey);
        }
    }
}