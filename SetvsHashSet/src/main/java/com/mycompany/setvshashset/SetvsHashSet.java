
package com.mycompany.setvshashset;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class SetvsHashSet {

    public static void main(String[] args) {
        
        
        
        
        Set<String> name = new HashSet<>();
        
        name.add("mehdi ");
        name.add("Emilia ");
        name.add("lenny  ");
        name.add("kilara  ");
        name.add("Maria   ");
        name.add("Lina ");
        name.add("Maria  ");
        name.add("Emaa ");
        name.add("Lousie ");
       // System.out.println(name);  
        
        System.out.println(name.contains("Gunay")); // yoxlayir true or false verir 
        System.out.println(name.isEmpty());
        System.out.println("");
        //System.out.println(name);
        
      Iterator<String>  nameIterator = name.iterator();
      while(nameIterator.hasNext()){
          System.out.println(nameIterator.next());
          
          List<Integer>numberList = new ArrayList<>();
          
          numberList.add(1);
          numberList.add(2);
          numberList.add(3);
          numberList.add(4);
          numberList.add(5);
          numberList.add(6);
          System.out.println(numberList);
          
          Set<Integer>numberSet = new HashSet<>();
          numberSet.addAll(numberList);
          System.out.println(numberSet);
          
      }
        
        
        
    }
}
