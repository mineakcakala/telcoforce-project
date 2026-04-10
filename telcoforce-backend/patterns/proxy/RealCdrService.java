package com.mine.telcoforce.patterns.proxy;

//Veritabanına gidip GERÇEK ve GİZLİ kayıtları getiren asıl sınıf
public class RealCdrService implements CdrService {
 
 public RealCdrService() {
     System.out.println("[SİSTEM] RealCdrService bellekte (RAM) ağır bir şekilde oluşturuldu...");
 }

 @Override
 public void getCdrDetails(String phoneNumber) {
     System.out.println("[GİZLİ VERİ] " + phoneNumber + " numaralı abone bugün 0532 999 88 77 ile 45 dk görüştü.");
 }
}