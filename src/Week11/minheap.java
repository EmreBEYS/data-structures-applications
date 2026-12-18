package Week11;

public class minheap {
    int minHeapDizi[];
    int sonIndex;

    public minheap(int boyut){
        minHeapDizi = new int[boyut];
        sonIndex = 0;
    }

    int SagCocukIndex(int index){return 2*index+2;}
    int SolCocukIndex(int index){return 2*index+1;}
    int ebeveyinIndex(int index){return (index-1)/2;}
    void yerdegistir(int index1, int index2){
        int yedek=minHeapDizi[index1];
        minHeapDizi[index1]=minHeapDizi[index2];
        minHeapDizi[index2]=yedek;

    }
    void ekle(int yeni) {
        if (sonIndex >= minHeapDizi.length) {
            return;
        }

        // sonIndex ilk boş konumu gösterir.
        int index = sonIndex;
        minHeapDizi[index] = yeni;
        sonIndex++;

        // Yeni değer ebeveyninden küçük olduğu sürece yukarı çıkar.
        while (index > 0) {
            int ebeveyn = ebeveyinIndex(index);
            if (minHeapDizi[index] >= minHeapDizi[ebeveyn]) {
                break;
            }
            yerdegistir(index, ebeveyn);
            index = ebeveyn;
        }
    }

    void minHeapYazdır(){
        for(int i=0 ;i<sonIndex;i++){
            System.out.print(minHeapDizi[i]+" ");
        }
        System.out.println();
        System.out.println("==============================");
    }

    int minHeapCek(){
        return 0; //Ödev
    }
}
