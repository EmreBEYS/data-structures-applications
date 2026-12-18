package Week11;

public class main {
    public static void main(String[] args) {
        minheap mh=new minheap(10);

        mh.ekle(10);
        mh.minHeapYazdır();
        mh.ekle(20);
        mh.minHeapYazdır();
        mh.ekle(30);
        mh.minHeapYazdır();
        mh.ekle(8);
        mh.minHeapYazdır();
    }
}
