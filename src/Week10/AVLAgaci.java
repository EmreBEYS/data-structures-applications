package Week10;


public class AVLAgaci {

    dugum kok;

    public AVLAgaci() {
        kok = null;
    }

    // =========================================
    // 1. YUKSEKLIK ISLEMLERI
    // =========================================

    public int yukseklik(dugum kok) {

        if (kok == null) {
            return 0;
        }

        return kok.yukseklik;
    }

    public int recYukseklik(dugum kok) {

        if (kok == null) {
            return 0;
        }

        return 1 + Math.max(
                recYukseklik(kok.sol),
                recYukseklik(kok.sag)
        );
    }

    public void yukseklikGuncelle(dugum kok) {

        kok.yukseklik = 1 + Math.max(
                yukseklik(kok.sol),
                yukseklik(kok.sag)
        );
    }

    // =========================================
    // 2. DENGE FAKTORU
    // =========================================

    public int dengeFaktoru(dugum kok) {

        if (kok == null) {
            return 0;
        }

        return yukseklik(kok.sol)
                - yukseklik(kok.sag);
    }

    // =========================================
    // 3. SAGA ROTASYON - LL
    // =========================================

    public dugum sagaRotasyon(dugum y) {

        dugum x = y.sol;
        dugum T2 = x.sag;

        x.sag = y;
        y.sol = T2;

        yukseklikGuncelle(y);
        yukseklikGuncelle(x);

        return x;
    }

    // =========================================
    // 4. SOLA ROTASYON - RR
    // =========================================

    public dugum solaRotasyon(dugum x) {

        dugum y = x.sag;
        dugum T2 = y.sol;

        y.sol = x;
        x.sag = T2;

        yukseklikGuncelle(x);
        yukseklikGuncelle(y);

        return y;
    }

    // =========================================
    // 5. SOL-SAG ROTASYON - LR
    // =========================================

    public dugum solSagRotasyon(dugum kok) {

        kok.sol = solaRotasyon(kok.sol);

        return sagaRotasyon(kok);
    }

    // =========================================
    // 6. SAG-SOL ROTASYON - RL
    // =========================================

    public dugum sagSolRotasyon(dugum kok) {

        kok.sag = sagaRotasyon(kok.sag);

        return solaRotasyon(kok);
    }

    // =========================================
    // 7. DENGELEME
    // =========================================

    public dugum dengele(dugum kok) {

        if (kok == null) {
            return null;
        }

        yukseklikGuncelle(kok);

        int denge = dengeFaktoru(kok);

        // LL durumu
        if (denge > 1 &&
                dengeFaktoru(kok.sol) >= 0) {

            return sagaRotasyon(kok);
        }

        // RR durumu
        if (denge < -1 &&
                dengeFaktoru(kok.sag) <= 0) {

            return solaRotasyon(kok);
        }

        // LR durumu
        if (denge > 1 &&
                dengeFaktoru(kok.sol) < 0) {

            return solSagRotasyon(kok);
        }

        // RL durumu
        if (denge < -1 &&
                dengeFaktoru(kok.sag) > 0) {

            return sagSolRotasyon(kok);
        }

        return kok;
    }

    // =========================================
    // 8. RECURSIVE EKLEME
    // =========================================

    public dugum recEkle(dugum kok, dugum yeni) {

        // Base Case
        if (kok == null) {
            return yeni;
        }

        if (yeni.key < kok.key) {

            kok.sol = recEkle(kok.sol, yeni);

        } else if (yeni.key > kok.key) {

            kok.sag = recEkle(kok.sag, yeni);

        } else {

            System.out.println("Bu key zaten mevcut!");

            return kok;
        }

        return dengele(kok);
    }

    public void ekle(int key, String ad, String soyAd) {

        dugum yeni = new dugum(key, ad, soyAd);

        kok = recEkle(kok, yeni);
    }

    // =========================================
    // 9. RECURSIVE ARAMA
    // =========================================

    public dugum recAra(dugum kok, int key) {

        // Base Case
        if (kok == null || kok.key == key) {
            return kok;
        }

        if (key < kok.key) {
            return recAra(kok.sol, key);
        }

        return recAra(kok.sag, key);
    }

    public dugum ara(int key) {

        return recAra(kok, key);
    }

    // =========================================
    // 10. RECURSIVE MINIMUM
    // =========================================

    public dugum recMin(dugum kok) {

        if (kok == null || kok.sol == null) {
            return kok;
        }

        return recMin(kok.sol);
    }

    // =========================================
    // 11. RECURSIVE MAKSIMUM
    // =========================================

    public dugum recMax(dugum kok) {

        if (kok == null || kok.sag == null) {
            return kok;
        }

        return recMax(kok.sag);
    }

    // =========================================
    // 12. RECURSIVE SILME
    // =========================================

    public dugum recSil(dugum kok, int key) {

        // Base Case
        if (kok == null) {
            return null;
        }

        if (key < kok.key) {

            kok.sol = recSil(kok.sol, key);

        } else if (key > kok.key) {

            kok.sag = recSil(kok.sag, key);

        } else {

            // Yaprak dugum veya tek sag cocuk
            if (kok.sol == null) {
                return kok.sag;
            }

            // Tek sol cocuk
            if (kok.sag == null) {
                return kok.sol;
            }

            // Iki cocuklu dugum

            dugum temp = recMin(kok.sag);

            kok.key = temp.key;
            kok.ad = temp.ad;
            kok.soyAd = temp.soyAd;

            kok.sag = recSil(kok.sag, temp.key);
        }

        // Silme sonrasi dengeleme

        return dengele(kok);
    }

    public void sil(int key) {

        if (ara(key) == null) {

            System.out.println("Dugum bulunamadi!");

            return;
        }

        kok = recSil(kok, key);

        System.out.println("Dugum silindi.");
    }

    // =========================================
    // 13. RECURSIVE INORDER - LNR
    // =========================================

    public void recInorder(dugum kok) {

        if (kok == null) {
            return;
        }

        recInorder(kok.sol);

        System.out.print(kok.key + " ");

        recInorder(kok.sag);
    }

    // =========================================
    // 14. RECURSIVE PREORDER - NLR
    // =========================================

    public void recPreorder(dugum kok) {

        if (kok == null) {
            return;
        }

        System.out.print(kok.key + " ");

        recPreorder(kok.sol);

        recPreorder(kok.sag);
    }

    // =========================================
    // 15. RECURSIVE POSTORDER - LRN
    // =========================================

    public void recPostorder(dugum kok) {

        if (kok == null) {
            return;
        }

        recPostorder(kok.sol);

        recPostorder(kok.sag);

        System.out.print(kok.key + " ");
    }

    // =========================================
    // 16. RECURSIVE DUGUM SAYISI
    // =========================================

    public int recDugumSayisi(dugum kok) {

        if (kok == null) {
            return 0;
        }

        return 1 + recDugumSayisi(kok.sol)
                + recDugumSayisi(kok.sag);
    }

    // =========================================
    // 17. RECURSIVE YAPRAK SAYISI
    // =========================================

    public int recYaprakSayisi(dugum kok) {

        if (kok == null) {
            return 0;
        }

        if (kok.sol == null && kok.sag == null) {
            return 1;
        }

        return recYaprakSayisi(kok.sol)
                + recYaprakSayisi(kok.sag);
    }

    // =========================================
    // 18. RECURSIVE AVL DOGRULAMA
    // =========================================

    private int recKontrol(dugum kok,
                           long min, long max) {

        if (kok == null) {
            return 0;
        }

        // BST ozelligini kontrol et
        if (kok.key <= min || kok.key >= max) {
            return -1;
        }

        int solH = recKontrol(
                kok.sol, min, kok.key
        );

        if (solH == -1) {
            return -1;
        }

        int sagH = recKontrol(
                kok.sag, kok.key, max
        );

        if (sagH == -1) {
            return -1;
        }

        // AVL denge sartini kontrol et
        if (Math.abs(solH - sagH) > 1) {
            return -1;
        }

        int gercekH = 1 + Math.max(solH, sagH);

        // Kayitli yukseklik dogru mu?
        if (kok.yukseklik != gercekH) {
            return -1;
        }

        return gercekH;
    }

    public boolean avlMi(dugum kok) {

        return recKontrol(
                kok, Long.MIN_VALUE, Long.MAX_VALUE
        ) != -1;
    }

    // =========================================
    // 19. RECURSIVE AGAC YAZDIRMA
    // =========================================

    public void recYazdir(dugum kok, int seviye) {

        if (kok == null) {
            return;
        }

        recYazdir(kok.sag, seviye + 1);

        System.out.println(
                "    ".repeat(seviye)
                        + kok.key
                        + " [H=" + kok.yukseklik
                        + ", BF=" + dengeFaktoru(kok)
                        + "]"
        );

        recYazdir(kok.sol, seviye + 1);
    }

    // =========================================
    // 20. RECURSIVE KAYIT LISTELEME
    // =========================================

    public void recListele(dugum kok) {

        if (kok == null) {
            return;
        }

        recListele(kok.sol);

        System.out.println(
                "Key: " + kok.key
                        + " | Ad: " + kok.ad
                        + " | Soyad: " + kok.soyAd
                        + " | BF: " + dengeFaktoru(kok)
        );

        recListele(kok.sag);
    }

    // =========================================
    // 21. BOS AGAC KONTROLU
    // =========================================

    public boolean bosMu() {

        return kok == null;
    }
}
