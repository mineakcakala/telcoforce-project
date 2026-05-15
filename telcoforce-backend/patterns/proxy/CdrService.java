package com.mine.telcoforce.patterns.proxy;

//CDR (Arama Kaydı) verilerine erişim kuralı
public interface CdrService {
 void getCdrDetails(String phoneNumber);
}
