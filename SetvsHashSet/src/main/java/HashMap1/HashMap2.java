
package HashMap1;

import java.util.HashMap;

public class HashMap2 {
      public static void main(String[] args){
          
     // HashMap oluşturma
       HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        // Anahtar-değer ekleme
        hashMap.put("John", 25);
        hashMap.put("Alice", 30);
        hashMap.put("Bob", 28);

        // Değere göre anahtar değerine erişim
        int johnsAge = hashMap.get("John");
        System.out.println("John'un yaşı: " + johnsAge);

        // Tüm anahtar-değer çiftlerini gezme
        for (String name : hashMap.keySet()) {
            int age = hashMap.get(name);
            System.out.println(name + "'un yaşı: " + age);
        }
    }     
 
          
          
}
