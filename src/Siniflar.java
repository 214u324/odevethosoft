/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author kevir
 */
class User {
    String ad;
    String email;

    User(String ad, String email) {
        this.ad = ad;
        this.email = email;
    }
}

class Product {
    String ad;
    double fiyat;
    int stok;

    Product(String ad, double fiyat, int stok) {
        this.ad = ad;
        this.fiyat = fiyat;
        this.stok = stok;
    }
}

class CartItem {
    Product urun;
    int adet;

    CartItem(Product urun, int adet) {
        this.urun = urun;
        this.adet = adet;
    }
}

class Cart {
    CartItem[] urunler = new CartItem[5];
    int sayi = 0;

    void ekle(Product urun, int adet) {
        if (adet > 0 && adet <= urun.stok && sayi < 5) {
            urunler[sayi] = new CartItem(urun, adet);
            sayi++;
            System.out.println("Sepete eklendi.");
        } else {
            System.out.println("Stok yetersiz.");
        }
    }

    void cikar(int no) {
        if (no >= 1 && no <= sayi) {
            for (int i = no - 1; i < sayi - 1; i++) {
                urunler[i] = urunler[i + 1];
            }
            sayi--;
            urunler[sayi] = null;
            System.out.println("Urun cikarildi.");
        }
    }

    void goster() {
        double toplam = 0;

        for (int i = 0; i < sayi; i++) {
            System.out.println(urunler[i].urun.ad);
            toplam = toplam + urunler[i].urun.fiyat * urunler[i].adet;
        }

        System.out.println("Toplam: " + toplam + " TL");
    }
}

class Order {
    User kullanici;
    double toplam = 0;
    String durum = "Beklemede";

    Order(User kullanici) {
        this.kullanici = kullanici;
    }

    void olustur(Cart sepet) {
        boolean uygun = true;

        for (int i = 0; i < sepet.sayi; i++) {
            if (sepet.urunler[i].adet > sepet.urunler[i].urun.stok) {
                uygun = false;
            }
        }

        if (uygun == true && sepet.sayi > 0) {
            for (int i = 0; i < sepet.sayi; i++) {
                Product p = sepet.urunler[i].urun;
                int adet = sepet.urunler[i].adet;

                p.stok = p.stok - adet;
                toplam = toplam + p.fiyat * adet;
            }

            durum = "Siparis olusturuldu";
            System.out.println("Siparis olusturuldu.");
        } else {
            System.out.println("Sepet bos veya stok yetersiz.");
        }
    }
}

class Payment {
    void ode(Order siparis) {
        if (siparis.toplam > 0 && siparis.durum.equals("Siparis olusturuldu")) {
            siparis.durum = "Odeme tamamlandi";
            System.out.println("Odeme basarili.");
        }
    }
}
