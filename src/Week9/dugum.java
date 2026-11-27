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
    void onceGezinti(dugum kok){
        if(kok==null){
            return;
        }
        System.out.println(kok.key+ " ");
        onceGezinti(kok.sol);
        onceGezinti(kok.sag);
    }
    void araGezinme(dugum kok){
        if(kok==null)
            return;
        araGezinme(kok.sol);
        System.out.println(kok.key+" ");
        araGezinme(kok.sag);
    }
    void sonraGezinti(dugum kok){
        if(kok==null)
            return;
        sonraGezinti(kok.sol);
        sonraGezinti(kok.sag);
        System.out.println(kok.key+" ");
    }
    dugum minBul(dugum kok) {

        if (kok.sol == null) {
            return kok;
        }

        return minBul(kok.sol);
    }

    dugum recSilme(dugum kok, int silinenKey) {

        // Silinecek düğüm bulunamadı
        if (kok == null) {
            return null;
        }

        if (silinenKey < kok.key) {
            // Sol alt ağaca git
            kok.sol = recSilme(kok.sol, silinenKey);
        }
        else if (silinenKey > kok.key) {
            // Sağ alt ağaca git
            kok.sag = recSilme(kok.sag, silinenKey);
        }
        else {
            // Silinecek düğüm bulundu

            // Durum 1: Çocuğu yok
            if (kok.sol == null && kok.sag == null) {
                return null;
            }

            // Durum 2: Sadece sağ çocuğu var
            if (kok.sol == null) {
                return kok.sag;
            }

            // Durum 2: Sadece sol çocuğu var
            if (kok.sag == null) {
                return kok.sol;
            }

            // Durum 3: İki çocuğu var
            dugum min = minBul(kok.sag);

            kok.key = min.key;
            kok.ad = min.ad;
            kok.soyAd = min.soyAd;

            // Eski minimum düğümü sil
            kok.sag = recSilme(kok.sag, min.key);
        }

        return kok;
    }
}