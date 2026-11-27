package Week9;

public class anasinif {
    public static void main(String[] args){
        dugum kok=new dugum(50,"ali","Cengiz");
        dugum dg2=new dugum(7,"Adnan","Ersan");
        dugum dg3=new dugum(70,"Erhan","Ersan");
        dugum dg4=new dugum(90,"Emre","kul");


        kok.recEkle(kok,dg2);
        kok.recEkle(kok,dg3);
        kok.recEkle(kok,dg4);

        System.out.println(kok.key);
        System.out.println(kok.sol.key);
        System.out.println(kok.sag.key);
        System.out.println(dg3.sag.key);
    }
}
