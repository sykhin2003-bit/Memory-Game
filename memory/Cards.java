package memory;
 
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
public class Cards {
     private String[] cardValues;
     private int size = 20;
     
     public Cards() {
    	 cardValues = new String[size];
    	 init();
     }
     private void init() {
    	 String[ ]marks = {"♠","♥"};
    	 int index = 0;
    	 for(String mark : marks) {
    		 for (int i = 1; i<=5 ; i++)
    		 {
    			 String val = mark + i;
    			 cardValues[index++] = val;
    			 cardValues[index++] = val;
    			
    		 }
    	 }
     }
     public void shuffle() {
    	 List<String> list = new ArrayList<>();
    	 for (String v: cardValues)list.add(v);
    	 Collections.shuffle(list);
    	 for (int i = 0; i< size; i++) cardValues[i] = list.get(i);
     }
     public String getValue(int index) {
    	 return cardValues[index];
     }
     public int getSize() {
    	 return size;
     }
}