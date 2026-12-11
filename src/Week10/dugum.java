package Week10;


public class dugum {

    int key;
    String ad;
    String soyAd;

    int yukseklik;

    dugum sol;
    dugum sag;

    public dugum(int key, String ad, String soyAd) {

        this.key = key;
        this.ad = ad;
        this.soyAd = soyAd;

        this.yukseklik = 1;

        sol = null;
        sag = null;
    }
}

