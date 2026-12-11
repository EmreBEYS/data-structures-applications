package Week10;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AVLAgaci agac = new AVLAgaci();

        int secim;

        do {

            System.out.println("\n======================");
            System.out.println("    AVL AGACI SISTEMI");
            System.out.println("======================");

            System.out.println("1  - Dugum ekle");
            System.out.println("2  - Dugum sil");
            System.out.println("3  - Dugum ara");
            System.out.println("4  - Inorder");
            System.out.println("5  - Preorder");
            System.out.println("6  - Postorder");
            System.out.println("7  - Minimum eleman");
            System.out.println("8  - Maksimum eleman");
            System.out.println("9  - Agac yuksekligi");
            System.out.println("10 - Dugum sayisi");
            System.out.println("11 - Yaprak sayisi");
            System.out.println("12 - AVL kontrolu");
            System.out.println("13 - Agaci yazdir");
            System.out.println("14 - Kayitlari listele");
            System.out.println("15 - Ornek veri ekle");
            System.out.println("0  - Cikis");

            System.out.print("Seciminiz: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Gecerli bir sayi giriniz.");
                secim = -1;
                continue;
            }

            secim = scanner.nextInt();

            scanner.nextLine();

            switch (secim) {

                case 1: {

                    System.out.print("Key: ");
                    int key = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Ad: ");
                    String ad = scanner.nextLine();

                    System.out.print("Soyad: ");
                    String soyAd = scanner.nextLine();

                    if (agac.ara(key) == null) {

                        agac.ekle(key, ad, soyAd);

                        System.out.println("Kayit eklendi.");

                    } else {

                        System.out.println("Key zaten mevcut!");
                    }

                    break;
                }

                case 2: {

                    System.out.print("Silinecek key: ");

                    int key = scanner.nextInt();

                    agac.sil(key);

                    break;
                }

                case 3: {

                    System.out.print("Aranacak key: ");

                    int key = scanner.nextInt();

                    dugum bulunan = agac.ara(key);

                    if (bulunan != null) {

                        System.out.println("Kayit bulundu.");

                        System.out.println(
                                "Key: " + bulunan.key
                        );

                        System.out.println(
                                "Ad: " + bulunan.ad
                        );

                        System.out.println(
                                "Soyad: " + bulunan.soyAd
                        );

                        System.out.println(
                                "Yukseklik: " + bulunan.yukseklik
                        );

                        System.out.println(
                                "BF: " + agac.dengeFaktoru(bulunan)
                        );

                    } else {

                        System.out.println("Kayit bulunamadi!");
                    }

                    break;
                }

                case 4: {

                    System.out.print("Inorder: ");

                    agac.recInorder(agac.kok);

                    System.out.println();

                    break;
                }

                case 5: {

                    System.out.print("Preorder: ");

                    agac.recPreorder(agac.kok);

                    System.out.println();

                    break;
                }

                case 6: {

                    System.out.print("Postorder: ");

                    agac.recPostorder(agac.kok);

                    System.out.println();

                    break;
                }

                case 7: {

                    dugum min = agac.recMin(agac.kok);

                    if (min != null) {

                        System.out.println(
                                "Minimum: " + min.key
                        );

                    } else {

                        System.out.println("Agac bos!");
                    }

                    break;
                }

                case 8: {

                    dugum max = agac.recMax(agac.kok);

                    if (max != null) {

                        System.out.println(
                                "Maksimum: " + max.key
                        );

                    } else {

                        System.out.println("Agac bos!");
                    }

                    break;
                }

                case 9: {

                    System.out.println(
                            "Agac yuksekligi: "
                                    + agac.recYukseklik(agac.kok)
                    );

                    break;
                }

                case 10: {

                    System.out.println(
                            "Dugum sayisi: "
                                    + agac.recDugumSayisi(agac.kok)
                    );

                    break;
                }

                case 11: {

                    System.out.println(
                            "Yaprak sayisi: "
                                    + agac.recYaprakSayisi(agac.kok)
                    );

                    break;
                }

                case 12: {

                    if (agac.avlMi(agac.kok)) {

                        System.out.println(
                                "Agac AVL ozelligine sahiptir."
                        );

                    } else {

                        System.out.println(
                                "Agac AVL ozelligine sahip degildir!"
                        );
                    }

                    break;
                }

                case 13: {

                    if (agac.bosMu()) {

                        System.out.println("Agac bos!");

                    } else {

                        agac.recYazdir(agac.kok, 0);
                    }

                    break;
                }

                case 14: {

                    agac.recListele(agac.kok);

                    break;
                }

                case 15: {

                    agac.ekle(10, "Ali", "Kaya");
                    agac.ekle(20, "Veli", "Demir");
                    agac.ekle(30, "Ayse", "Celik");
                    agac.ekle(40, "Mehmet", "Ak");
                    agac.ekle(50, "Fatma", "Can");
                    agac.ekle(25, "Ahmet", "Yildiz");

                    System.out.println(
                            "Ornek veri ekleme islemi tamamlandi."
                    );

                    break;
                }

                case 0: {

                    System.out.println("Program kapatiliyor.");

                    break;
                }

                default: {

                    System.out.println("Gecersiz secim!");
                }
            }

        } while (secim != 0);

        scanner.close();
    }
}
