package Week9;

public class dugum {
    int key;
    String ad;
    String soyAd;


    //Referanslara sol ve sag
    dugum sag, sol;

    dugum(int key,String ad,String soyAd){
        this.key=key;
        this.ad=ad;
        this.soyAd=soyAd;
        sag=sol=null;
    }
    void recEkle(dugum kok,dugum yeni){
        if(yeni.key < kok.key){
            //Sola git
            if(kok.sol==null){
                //Eklenecek yer bulundu.
                kok.sol=yeni;
            }
            else{
                // Sol dugume devret.
                recEkle(kok.sol,yeni);
            }
        }
        else{
            //saga git
            if(kok.sag==null){
                kok.sag=yeni;
            }
            else{
                recEkle(kok.sag,yeni);
            }
        }
    }

}
