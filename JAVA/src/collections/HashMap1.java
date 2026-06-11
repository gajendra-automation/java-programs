package collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class HashMap1 {
	public static void main(String[] args) {
		HashMap hm=new HashMap();
	    hm.put(101,"Gajendra");
	    hm.put(102,"Gajendra1");
	    hm.put(103,"Gajendra2");
	    hm.put(104,"Gajendra2");
	    hm.put(105,"Gajendra2");
	    System.out.println(hm);
			Collection v=hm.values();
			System.out.println(v);
			Set k=hm.keySet();
			System.out.println(k);
	
		
	}
}
