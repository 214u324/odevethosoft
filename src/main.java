/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author kevir
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner ruzgar = new Scanner(System.in);

        // kullanıcı olusturmak icin
        System.out.print("Adiniz: ");
        String ad = ruzgar.nextLine();

        System.out.print("E-posta: ");
        String email = ruzgar.nextLine();

        User kullanici = new User(ad, email);

        // ürünler
        Product urun1 = new Product("Klavye", 500, 10);
        Product urun2 = new Product("Mouse", 300, 5);

        Cart sepet = new Cart();

        int secim = 1;

        while (secim != 0 && secim != 5) {

            System.out.println("\nMUSTERİ PANELİ");
            System.out.println("1 - Urunleri goster");
            System.out.println("2 - Sepete urun ekle");
            System.out.println("3 - Sepeti goster");
            System.out.println("4 - Sepetten urun cikar");
            System.out.println("5 - Siparis ver");
            System.out.println("0 - Cikis");

            System.out.print("Secim: ");
            secim = ruzgar.nextInt();

            if (secim == 1) {
                System.out.println("1 - Klavye 500 TL Stok: " + urun1.stok);
                System.out.println("2 - Mouse 300 TL Stok: " + urun2.stok);
            }

            else if (secim == 2) {
                System.out.print("Urun numarasi: ");
                int no = ruzgar.nextInt();

                System.out.print("Adet: ");
                int adet = ruzgar.nextInt();

                if (no == 1) {
                    sepet.ekle(urun1, adet);
                } else if (no == 2) {
                    sepet.ekle(urun2, adet);
                }
            }

            else if (secim == 3) {
                sepet.goster();
            }

            else if (secim == 4) {
                sepet.goster();

                System.out.print("Cikarilacak urun numarasi: ");
                int no = ruzgar.nextInt();

                sepet.cikar(no);
            }

            else if (secim == 5) {
                Order siparis = new Order(kullanici);
                siparis.olustur(sepet);

                Payment odeme = new Payment();
                odeme.ode(siparis);

                System.out.println("Musteri: " + kullanici.ad);
                System.out.println("Toplam: " + siparis.toplam + " TL");
                System.out.println("Durum: " + siparis.durum);
            }
        }

        System.out.println("Program kapatildi.");
    }
}
