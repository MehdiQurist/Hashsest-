
package HashMap1;

import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {
        // ArrayList oluşturma
        ArrayList<String> arrayList = new ArrayList<String>();

        // Eleman ekleme
        arrayList.add("Red");
        arrayList.add("Green");
        arrayList.add("Blue");

        // Belirli bir index'e eleman ekleme
        arrayList.add(1, "Yellow");

        // Elemanları gezme ve yazdırma
        System.out.println("ArrayList içeriği:");
        for (String color : arrayList) {
            System.out.println(color);
        }

        // Eleman sayısını alma
        int size = arrayList.size();
        System.out.println("ArrayList boyutu: " + size);

        // Belirli bir index'teki elemanı alma
        String element = arrayList.get(2);
        System.out.println("2. index'teki eleman: " + element);

        // Elemanı listeden silme
        arrayList.remove("Green");
        System.out.println("Green rengi listeden silindi.");

        // Elemanların varlığını kontrol etme
        boolean containsBlue = arrayList.contains("Blue");
        System.out.println("Mavi renk listede mi? " + containsBlue);
    }
    }
    
  
    

